package com.patrones.citasmedicas.state;

import com.patrones.citasmedicas.exception.InvalidStateException;
import com.patrones.citasmedicas.model.CitaMedica;
import com.patrones.citasmedicas.model.EstadoCitaEnum;

public class CitaSolicitadaState implements EstadoCita {

    @Override
    public void confirmar(CitaMedica citaMedica) {
        citaMedica.setEstado(EstadoCitaEnum.CONFIRMADA);
    }

    @Override
    public void cancelar(CitaMedica citaMedica) {
        citaMedica.setEstado(EstadoCitaEnum.CANCELADA);
    }

    @Override
    public void iniciarAtencion(CitaMedica citaMedica) {
        throw new InvalidStateException("No se puede iniciar la atencion de una cita que aun esta solicitada.");
    }

    @Override
    public void finalizarAtencion(CitaMedica citaMedica) {
        throw new InvalidStateException("No se puede finalizar una cita que aun no ha iniciado atencion.");
    }
}