package com.patrones.citasmedicas.service;

import com.patrones.citasmedicas.dto.request.ActualizarCitaRequest;
import com.patrones.citasmedicas.dto.request.CrearCitaRequest;
import com.patrones.citasmedicas.dto.response.CitaMedicaResponse;

import java.util.List;

public interface CitaMedicaService {

    CitaMedicaResponse crearCita(CrearCitaRequest request);

    List<CitaMedicaResponse> listarCitas();

    CitaMedicaResponse buscarCitaPorId(Long id);

    CitaMedicaResponse actualizarCita(Long id, ActualizarCitaRequest request);

    CitaMedicaResponse confirmarCita(Long id);

    CitaMedicaResponse cancelarCita(Long id);

    CitaMedicaResponse iniciarAtencion(Long id);

    CitaMedicaResponse finalizarAtencion(Long id);

    void eliminarCita(Long id);
}