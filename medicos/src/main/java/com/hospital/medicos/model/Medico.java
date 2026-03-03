package com.hospital.medicos.model;

import jakarta.persistence.*;

@Entity
@Table(name="medicos", uniqueConstraints = @UniqueConstraint(columnNames = "numeroColegiado"))
public class Medico {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable=false)
  private String nombre;

  @Column(nullable=false)
  private String especialidad;

  @Column(nullable=false, unique=true)
  private String numeroColegiado;

  public Medico() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }

  public String getEspecialidad() { return especialidad; }
  public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

  public String getNumeroColegiado() { return numeroColegiado; }
  public void setNumeroColegiado(String numeroColegiado) { this.numeroColegiado = numeroColegiado; }
}
