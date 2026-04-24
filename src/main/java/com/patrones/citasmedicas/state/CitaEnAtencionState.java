package com.patrones.citasmedicas.state;

import com.patrones.citasmedicas.exception.InvalidStateException;
import com.patrones.citasmedicas.model.CitaMedica;
import com.patrones.citasmedicas.model.EstadoCitaEnum;

public class CitaEnAtencionState implements EstadoCita {

    @Override
    public void confirmar(CitaMedica citaMedica) {
        throw new InvalidStateException("No se puede confirmar una cita que ya esta en atencion.");
    }

    @Override
    public void cancelar(CitaMedica citaMedica) {
        throw new InvalidStateException("No se puede cancelar una cita que ya esta en atencion.");
    }

    @Override
    public void iniciarAtencion(CitaMedica citaMedica) {
        throw new InvalidStateException("La cita ya se encuentra en atencion.");
    }

    @Override
    public void finalizarAtencion(CitaMedica citaMedica) {
        citaMedica.setEstado(EstadoCitaEnum.ATENDIDA);
    }
}