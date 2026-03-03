package com.hospital.medicos.dto;

import jakarta.validation.constraints.NotBlank;

public class MedicoRequest {
  @NotBlank private String nombre;
  @NotBlank private String especialidad;
  @NotBlank private String numeroColegiado;

  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }

  public String getEspecialidad() { return especialidad; }
  public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

  public String getNumeroColegiado() { return numeroColegiado; }
  public void setNumeroColegiado(String numeroColegiado) { this.numeroColegiado = numeroColegiado; }
}
