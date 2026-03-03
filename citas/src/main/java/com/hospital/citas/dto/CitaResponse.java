package com.hospital.citas.dto;

import com.hospital.citas.model.EstadoCita;

import java.time.LocalDateTime;

public class CitaResponse {

    private Long id;
    private Long pacienteId;
    private Long medicoId;
    private LocalDateTime fechaHora;
    private EstadoCita estado;

    public CitaResponse() {}

    public CitaResponse(Long id, Long pacienteId, Long medicoId, LocalDateTime fechaHora, EstadoCita estado) {
        this.id = id;
        this.pacienteId = pacienteId;
        this.medicoId = medicoId;
        this.fechaHora = fechaHora;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public Long getPacienteId() { return pacienteId; }
    public Long getMedicoId() { return medicoId; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public EstadoCita getEstado() { return estado; }

    public void setId(Long id) { this.id = id; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }
    public void setMedicoId(Long medicoId) { this.medicoId = medicoId; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public void setEstado(EstadoCita estado) { this.estado = estado; }
}