package com.hospital.medicos.repo;

import com.hospital.medicos.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
  boolean existsByNumeroColegiado(String numeroColegiado);
  List<Medico> findByEspecialidadIgnoreCase(String especialidad);
}
