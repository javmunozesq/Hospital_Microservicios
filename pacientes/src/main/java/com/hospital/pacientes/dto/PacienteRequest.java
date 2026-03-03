package com.hospital.pacientes.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class PacienteRequest {
  @NotBlank
  private String nombre;

  @NotBlank
  private String apellido;

  @NotBlank
  @Pattern(regexp = "^[0-9]{8}[A-Za-z]$", message = "dni inválido (ej: 12345678Z)")
  private String dni;

  @NotNull
  @Past(message = "fechaNacimiento debe ser pasada")
  private LocalDate fechaNacimiento;

  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }

  public String getApellido() { return apellido; }
  public void setApellido(String apellido) { this.apellido = apellido; }

  public String getDni() { return dni; }
  public void setDni(String dni) { this.dni = dni; }

  public LocalDate getFechaNacimiento() { return fechaNacimiento; }
  public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
}
