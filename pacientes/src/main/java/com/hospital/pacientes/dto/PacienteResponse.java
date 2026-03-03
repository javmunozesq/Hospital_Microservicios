package com.hospital.pacientes.dto;

import java.time.LocalDate;

public class PacienteResponse {
  private Long id;
  private String nombre;
  private String apellido;
  private String dni;
  private LocalDate fechaNacimiento;

  public PacienteResponse(Long id, String nombre, String apellido, String dni, LocalDate fechaNacimiento) {
    this.id = id;
    this.nombre = nombre;
    this.apellido = apellido;
    this.dni = dni;
    this.fechaNacimiento = fechaNacimiento;
  }

  public Long getId() { return id; }
  public String getNombre() { return nombre; }
  public String getApellido() { return apellido; }
  public String getDni() { return dni; }
  public LocalDate getFechaNacimiento() { return fechaNacimiento; }
}
