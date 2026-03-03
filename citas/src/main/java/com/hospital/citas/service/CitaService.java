package com.hospital.citas.service;

import com.hospital.citas.dto.CitaRequest;
import com.hospital.citas.dto.CitaResponse;
import com.hospital.citas.exception.BadRequestException;
import com.hospital.citas.exception.NotFoundException;
import com.hospital.citas.model.Cita;
import com.hospital.citas.model.EstadoCita;
import com.hospital.citas.repo.CitaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CitaService {

    private final CitaRepository citaRepository;
    private final WebClient pacientesWebClient;
    private final WebClient medicosWebClient;

    public CitaService(CitaRepository citaRepository,
                       WebClient pacientesWebClient,
                       WebClient medicosWebClient) {
        this.citaRepository = citaRepository;
        this.pacientesWebClient = pacientesWebClient;
        this.medicosWebClient = medicosWebClient;
    }

    public CitaResponse crear(CitaRequest req) {

        // Regla: no fecha pasada (extra por seguridad, además de @Future)
        if (req.getFechaHora().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("No se puede crear una cita con fecha pasada");
        }

        // Regla: verificar paciente existe (REST)
        verificarPacienteExiste(req.getPacienteId());

        // Regla: verificar medico existe (REST)
        verificarMedicoExiste(req.getMedicoId());

        // Estado inicial: PROGRAMADA
        Cita cita = new Cita(req.getPacienteId(), req.getMedicoId(), req.getFechaHora(), EstadoCita.PROGRAMADA);
        Cita guardada = citaRepository.save(cita);

        return toResponse(guardada);
    }

    public List<CitaResponse> listar() {
        return citaRepository.findAll().stream().map(this::toResponse).toList();
    }

    public CitaResponse obtenerPorId(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Cita no encontrada con id: " + id));
        return toResponse(cita);
    }

    public CitaResponse cancelar(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Cita no encontrada con id: " + id));

        if (cita.getEstado() == EstadoCita.CANCELADA) {
            throw new BadRequestException("La cita ya está CANCELADA");
        }

        cita.setEstado(EstadoCita.CANCELADA);
        Cita updated = citaRepository.save(cita);
        return toResponse(updated);
    }

    private void verificarPacienteExiste(Long pacienteId) {
        try {
            // Si pacientes devuelve 404 -> error
            pacientesWebClient.get()
                    .uri("/pacientes/{id}", pacienteId)
                    .retrieve()
                    .toBodilessEntity()
                    .block();
        } catch (Exception ex) {
            throw new NotFoundException("Paciente no existe con id: " + pacienteId);
        }
    }

    private void verificarMedicoExiste(Long medicoId) {
        try {
            medicosWebClient.get()
                    .uri("/medicos/{id}", medicoId)
                    .retrieve()
                    .toBodilessEntity()
                    .block();
        } catch (Exception ex) {
            throw new NotFoundException("Médico no existe con id: " + medicoId);
        }
    }

    private CitaResponse toResponse(Cita c) {
        return new CitaResponse(
                c.getId(),
                c.getPacienteId(),
                c.getMedicoId(),
                c.getFechaHora(),
                c.getEstado()
        );
    }
}