package com.hospital.pacientes.service;

import com.hospital.pacientes.dto.*;
import com.hospital.pacientes.exception.*;
import com.hospital.pacientes.model.Paciente;
import com.hospital.pacientes.repo.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

  private final PacienteRepository repo;

  public PacienteService(PacienteRepository repo) {
    this.repo = repo;
  }

  public PacienteResponse crear(PacienteRequest req) {
    if (repo.existsByDni(req.getDni())) {
      throw new BadRequestException("Ya existe un paciente con ese DNI");
    }

    Paciente p = new Paciente();
    p.setNombre(req.getNombre());
    p.setApellido(req.getApellido());
    p.setDni(req.getDni());
    p.setFechaNacimiento(req.getFechaNacimiento());

    Paciente saved = repo.save(p);
    return toResponse(saved);
  }

  public List<PacienteResponse> listar() {
    return repo.findAll().stream().map(this::toResponse).toList();
  }

  public PacienteResponse porId(Long id) {
    Paciente p = repo.findById(id)
        .orElseThrow(() -> new NotFoundException("Paciente no encontrado: " + id));
    return toResponse(p);
  }

  public PacienteResponse actualizar(Long id, PacienteRequest req) {
    Paciente p = repo.findById(id)
        .orElseThrow(() -> new NotFoundException("Paciente no encontrado: " + id));

    if (!p.getDni().equals(req.getDni()) && repo.existsByDni(req.getDni())) {
      throw new BadRequestException("DNI ya usado por otro paciente");
    }

    p.setNombre(req.getNombre());
    p.setApellido(req.getApellido());
    p.setDni(req.getDni());
    p.setFechaNacimiento(req.getFechaNacimiento());

    return toResponse(repo.save(p));
  }

  private PacienteResponse toResponse(Paciente p) {
    return new PacienteResponse(
        p.getId(),
        p.getNombre(),
        p.getApellido(),
        p.getDni(),
        p.getFechaNacimiento()
    );
  }
}
