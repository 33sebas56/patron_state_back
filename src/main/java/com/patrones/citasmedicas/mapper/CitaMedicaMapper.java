package com.patrones.citasmedicas.mapper;

import com.patrones.citasmedicas.dto.response.CitaMedicaResponse;
import com.patrones.citasmedicas.model.CitaMedica;
import org.springframework.stereotype.Component;

@Component
public class CitaMedicaMapper {

    public CitaMedicaResponse toResponse(CitaMedica citaMedica) {
        CitaMedicaResponse response = new CitaMedicaResponse();

        response.setId(citaMedica.getId());

        if (citaMedica.getPaciente() != null) {
            response.setPacienteId(citaMedica.getPaciente().getId());
            response.setNombrePaciente(citaMedica.getPaciente().getNombre());
            response.setDocumentoPaciente(citaMedica.getPaciente().getDocumento());
            response.setTelefonoPaciente(citaMedica.getPaciente().getTelefono());
            response.setCorreoPaciente(citaMedica.getPaciente().getCorreo());
        }

        if (citaMedica.getMedico() != null) {
            response.setMedicoId(citaMedica.getMedico().getId());
            response.setNombreMedico(citaMedica.getMedico().getNombre());
            response.setEspecialidadMedico(citaMedica.getMedico().getEspecialidad());
            response.setCorreoMedico(citaMedica.getMedico().getCorreo());
        }

        response.setFechaHora(citaMedica.getFechaHora());
        response.setMotivo(citaMedica.getMotivo());

        if (citaMedica.getEstado() != null) {
            response.setEstado(citaMedica.getEstado().name());
        }

        response.setObservaciones(citaMedica.getObservaciones());

        return response;
    }

    public CitaMedicaResponse toResponse(CitaMedica citaMedica, String mensaje) {
        CitaMedicaResponse response = toResponse(citaMedica);
        response.setMensaje(mensaje);
        return response;
    }
}