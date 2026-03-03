package com.hospital.medicos.controller;

import com.hospital.medicos.dto.*;
import com.hospital.medicos.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

  private final MedicoService service;
  public MedicoController(MedicoService service) { this.service = service; }

  @PostMapping
  public ResponseEntity<MedicoResponse> crear(@Valid @RequestBody MedicoRequest req) {
    return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(req));
  }

  @GetMapping
  public List<MedicoResponse> listar() { return service.listar(); }

  @GetMapping("/{id}")
  public MedicoResponse porId(@PathVariable Long id) { return service.porId(id); }

  @GetMapping("/especialidad/{esp}")
  public List<MedicoResponse> porEspecialidad(@PathVariable String esp) {
    return service.porEspecialidad(esp);
  }
}
