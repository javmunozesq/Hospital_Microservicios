package com.hospital.medicos.service;

import com.hospital.medicos.dto.*;
import com.hospital.medicos.exception.*;
import com.hospital.medicos.model.Medico;
import com.hospital.medicos.repo.MedicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoService {

  private final MedicoRepository repo;

  public MedicoService(MedicoRepository repo) { this.repo = repo; }

  public MedicoResponse crear(MedicoRequest req) {
    if (repo.existsByNumeroColegiado(req.getNumeroColegiado())) {
      throw new BadRequestException("Ya existe un médico con ese número colegiado");
    }
    Medico m = new Medico();
    m.setNombre(req.getNombre());
    m.setEspecialidad(req.getEspecialidad());
    m.setNumeroColegiado(req.getNumeroColegiado());
    return toResponse(repo.save(m));
  }

  public List<MedicoResponse> listar() {
    return repo.findAll().stream().map(this::toResponse).toList();
  }

  public MedicoResponse porId(Long id) {
    Medico m = repo.findById(id).orElseThrow(() -> new NotFoundException("Médico no encontrado: " + id));
    return toResponse(m);
  }

  public List<MedicoResponse> porEspecialidad(String esp) {
    return repo.findByEspecialidadIgnoreCase(esp).stream().map(this::toResponse).toList();
  }

  private MedicoResponse toResponse(Medico m) {
    return new MedicoResponse(m.getId(), m.getNombre(), m.getEspecialidad(), m.getNumeroColegiado());
  }
}
