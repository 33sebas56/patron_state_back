package com.patrones.citasmedicas.service.impl;

import com.patrones.citasmedicas.dto.request.ActualizarCitaRequest;
import com.patrones.citasmedicas.dto.request.CrearCitaRequest;
import com.patrones.citasmedicas.dto.response.CitaMedicaResponse;
import com.patrones.citasmedicas.exception.InvalidStateException;
import com.patrones.citasmedicas.exception.ResourceNotFoundException;
import com.patrones.citasmedicas.mapper.CitaMedicaMapper;
import com.patrones.citasmedicas.model.CitaMedica;
import com.patrones.citasmedicas.model.EstadoCitaEnum;
import com.patrones.citasmedicas.model.Medico;
import com.patrones.citasmedicas.model.Paciente;
import com.patrones.citasmedicas.repository.CitaMedicaRepository;
import com.patrones.citasmedicas.repository.MedicoRepository;
import com.patrones.citasmedicas.repository.PacienteRepository;
import com.patrones.citasmedicas.service.CitaMedicaService;
import com.patrones.citasmedicas.state.CitaAtendidaState;
import com.patrones.citasmedicas.state.CitaCanceladaState;
import com.patrones.citasmedicas.state.CitaConfirmadaState;
import com.patrones.citasmedicas.state.CitaEnAtencionState;
import com.patrones.citasmedicas.state.CitaSolicitadaState;
import com.patrones.citasmedicas.state.EstadoCita;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaMedicaServiceImpl implements CitaMedicaService {

    private final CitaMedicaRepository citaMedicaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;
    private final CitaMedicaMapper citaMedicaMapper;

    public CitaMedicaServiceImpl(CitaMedicaRepository citaMedicaRepository,
                                 PacienteRepository pacienteRepository,
                                 MedicoRepository medicoRepository,
                                 CitaMedicaMapper citaMedicaMapper) {
        this.citaMedicaRepository = citaMedicaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
        this.citaMedicaMapper = citaMedicaMapper;
    }

    @Override
    public CitaMedicaResponse crearCita(CrearCitaRequest request) {
        Medico medico = medicoRepository.findById(request.getMedicoId())
                .orElseThrow(() -> new ResourceNotFoundException("No existe un medico con id: " + request.getMedicoId()));

        Paciente paciente = pacienteRepository.findByDocumento(request.getDocumentoPaciente())
                .orElseGet(() -> {
                    Paciente nuevoPaciente = new Paciente();
                    nuevoPaciente.setNombre(request.getNombrePaciente());
                    nuevoPaciente.setDocumento(request.getDocumentoPaciente());
                    nuevoPaciente.setTelefono(request.getTelefonoPaciente());
                    nuevoPaciente.setCorreo(request.getCorreoPaciente());
                    return pacienteRepository.save(nuevoPaciente);
                });

        CitaMedica citaMedica = new CitaMedica();
        citaMedica.setPaciente(paciente);
        citaMedica.setMedico(medico);
        citaMedica.setFechaHora(request.getFechaHora());
        citaMedica.setMotivo(request.getMotivo());
        citaMedica.setObservaciones(request.getObservaciones());
        citaMedica.setEstado(EstadoCitaEnum.SOLICITADA);

        CitaMedica citaGuardada = citaMedicaRepository.save(citaMedica);

        return citaMedicaMapper.toResponse(citaGuardada, "Cita medica creada correctamente en estado SOLICITADA.");
    }

    @Override
    public List<CitaMedicaResponse> listarCitas() {
        return citaMedicaRepository.findAll()
                .stream()
                .map(citaMedicaMapper::toResponse)
                .toList();
    }

    @Override
    public CitaMedicaResponse buscarCitaPorId(Long id) {
        CitaMedica citaMedica = obtenerCitaPorId(id);
        return citaMedicaMapper.toResponse(citaMedica);
    }

    @Override
    public CitaMedicaResponse actualizarCita(Long id, ActualizarCitaRequest request) {
        CitaMedica citaMedica = obtenerCitaPorId(id);

        if (citaMedica.getEstado() == EstadoCitaEnum.ATENDIDA || citaMedica.getEstado() == EstadoCitaEnum.CANCELADA) {
            throw new InvalidStateException("No se puede actualizar una cita que ya fue atendida o cancelada.");
        }

        citaMedica.setFechaHora(request.getFechaHora());
        citaMedica.setMotivo(request.getMotivo());
        citaMedica.setObservaciones(request.getObservaciones());

        CitaMedica citaActualizada = citaMedicaRepository.save(citaMedica);

        return citaMedicaMapper.toResponse(citaActualizada, "Cita medica actualizada correctamente.");
    }

    @Override
    public CitaMedicaResponse confirmarCita(Long id) {
        CitaMedica citaMedica = obtenerCitaPorId(id);

        EstadoCita estadoActual = obtenerEstado(citaMedica);
        estadoActual.confirmar(citaMedica);

        CitaMedica citaActualizada = citaMedicaRepository.save(citaMedica);

        return citaMedicaMapper.toResponse(citaActualizada, "Cita confirmada correctamente.");
    }

    @Override
    public CitaMedicaResponse cancelarCita(Long id) {
        CitaMedica citaMedica = obtenerCitaPorId(id);

        EstadoCita estadoActual = obtenerEstado(citaMedica);
        estadoActual.cancelar(citaMedica);

        CitaMedica citaActualizada = citaMedicaRepository.save(citaMedica);

        return citaMedicaMapper.toResponse(citaActualizada, "Cita cancelada correctamente.");
    }

    @Override
    public CitaMedicaResponse iniciarAtencion(Long id) {
        CitaMedica citaMedica = obtenerCitaPorId(id);

        EstadoCita estadoActual = obtenerEstado(citaMedica);
        estadoActual.iniciarAtencion(citaMedica);

        CitaMedica citaActualizada = citaMedicaRepository.save(citaMedica);

        return citaMedicaMapper.toResponse(citaActualizada, "Atencion medica iniciada correctamente.");
    }

    @Override
    public CitaMedicaResponse finalizarAtencion(Long id) {
        CitaMedica citaMedica = obtenerCitaPorId(id);

        EstadoCita estadoActual = obtenerEstado(citaMedica);
        estadoActual.finalizarAtencion(citaMedica);

        CitaMedica citaActualizada = citaMedicaRepository.save(citaMedica);

        return citaMedicaMapper.toResponse(citaActualizada, "Atencion medica finalizada correctamente.");
    }

    @Override
    public void eliminarCita(Long id) {
        CitaMedica citaMedica = obtenerCitaPorId(id);
        citaMedicaRepository.delete(citaMedica);
    }

    private CitaMedica obtenerCitaPorId(Long id) {
        return citaMedicaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe una cita medica con id: " + id));
    }

    private EstadoCita obtenerEstado(CitaMedica citaMedica) {
        if (citaMedica.getEstado() == EstadoCitaEnum.SOLICITADA) {
            return new CitaSolicitadaState();
        }

        if (citaMedica.getEstado() == EstadoCitaEnum.CONFIRMADA) {
            return new CitaConfirmadaState();
        }

        if (citaMedica.getEstado() == EstadoCitaEnum.EN_ATENCION) {
            return new CitaEnAtencionState();
        }

        if (citaMedica.getEstado() == EstadoCitaEnum.ATENDIDA) {
            return new CitaAtendidaState();
        }

        if (citaMedica.getEstado() == EstadoCitaEnum.CANCELADA) {
            return new CitaCanceladaState();
        }

        throw new InvalidStateException("Estado de cita no reconocido.");
    }
}