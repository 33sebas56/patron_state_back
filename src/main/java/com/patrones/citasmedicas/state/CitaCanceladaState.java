package com.patrones.citasmedicas.state;

import com.patrones.citasmedicas.exception.InvalidStateException;
import com.patrones.citasmedicas.model.CitaMedica;

public class CitaCanceladaState implements EstadoCita {

    @Override
    public void confirmar(CitaMedica citaMedica) {
        throw new InvalidStateException("No se puede confirmar una cita cancelada.");
    }

    @Override
    public void cancelar(CitaMedica citaMedica) {
        throw new InvalidStateException("La cita ya se encuentra cancelada.");
    }

    @Override
    public void iniciarAtencion(CitaMedica citaMedica) {
        throw new InvalidStateException("No se puede iniciar atencion de una cita cancelada.");
    }

    @Override
    public void finalizarAtencion(CitaMedica citaMedica) {
        throw new InvalidStateException("No se puede finalizar una cita cancelada.");
    }
}