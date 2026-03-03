package com.hospital.medicos.dto;

public class MedicoResponse {
  private Long id;
  private String nombre;
  private String especialidad;
  private String numeroColegiado;

  public MedicoResponse(Long id, String nombre, String especialidad, String numeroColegiado) {
    this.id=id;
    this.nombre=nombre;
    this.especialidad=especialidad;
    this.numeroColegiado=numeroColegiado;
  }

  public Long getId() { return id; }
  public String getNombre() { return nombre; }
  public String getEspecialidad() { return especialidad; }
  public String getNumeroColegiado() { return numeroColegiado; }
}
