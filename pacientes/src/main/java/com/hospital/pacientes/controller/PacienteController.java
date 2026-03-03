package com.hospital.pacientes.controller;

import com.hospital.pacientes.dto.*;
import com.hospital.pacientes.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

  private final PacienteService service;

  public PacienteController(PacienteService service) {
    this.service = service;
  }

  @PostMapping
  public ResponseEntity<PacienteResponse> crear(@Valid @RequestBody PacienteRequest req) {
    return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(req));
  }

  @GetMapping
  public List<PacienteResponse> listar() {
    return service.listar();
  }

  @GetMapping("/{id}")
  public PacienteResponse porId(@PathVariable Long id) {
    return service.porId(id);
  }

  @PutMapping("/{id}")
  public PacienteResponse actualizar(@PathVariable Long id, @Valid @RequestBody PacienteRequest req) {
    return service.actualizar(id, req);
  }
}
