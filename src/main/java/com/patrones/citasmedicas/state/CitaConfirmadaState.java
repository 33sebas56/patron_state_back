package com.patrones.citasmedicas.state;

import com.patrones.citasmedicas.exception.InvalidStateException;
import com.patrones.citasmedicas.model.CitaMedica;
import com.patrones.citasmedicas.model.EstadoCitaEnum;

public class CitaConfirmadaState implements EstadoCita {

    @Override
    public void confirmar(CitaMedica citaMedica) {
        throw new InvalidStateException("La cita ya se encuentra confirmada.");
    }

    @Override
    public void cancelar(CitaMedica citaMedica) {
        citaMedica.setEstado(EstadoCitaEnum.CANCELADA);
    }

    @Override
    public void iniciarAtencion(CitaMedica citaMedica) {
        citaMedica.setEstado(EstadoCitaEnum.EN_ATENCION);
    }

    @Override
    public void finalizarAtencion(CitaMedica citaMedica) {
        throw new InvalidStateException("No se puede finalizar una cita que aun no esta en atencion.");
    }
}