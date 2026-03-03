package com.hospital.citas.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class CitaRequest {

    @NotNull(message = "pacienteId es obligatorio")
    private Long pacienteId;

    @NotNull(message = "medicoId es obligatorio")
    private Long medicoId;

    @NotNull(message = "fechaHora es obligatoria")
    @Future(message = "No se puede crear una cita con fecha pasada")
    private LocalDateTime fechaHora;

    public CitaRequest() {}

    public Long getPacienteId() { return pacienteId; }
    public Long getMedicoId() { return medicoId; }
    public LocalDateTime getFechaHora() { return fechaHora; }

    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }
    public void setMedicoId(Long medicoId) { this.medicoId = medicoId; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
}