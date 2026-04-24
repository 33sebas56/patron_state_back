package com.patrones.citasmedicas.repository;

import com.patrones.citasmedicas.model.CitaMedica;
import com.patrones.citasmedicas.model.EstadoCitaEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Long> {

    List<CitaMedica> findByEstado(EstadoCitaEnum estado);

    List<CitaMedica> findByPacienteId(Long pacienteId);

    List<CitaMedica> findByMedicoId(Long medicoId);
}