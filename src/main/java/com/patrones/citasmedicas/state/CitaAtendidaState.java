package com.patrones.citasmedicas.state;

import com.patrones.citasmedicas.exception.InvalidStateException;
import com.patrones.citasmedicas.model.CitaMedica;

public class CitaAtendidaState implements EstadoCita {

    @Override
    public void confirmar(CitaMedica citaMedica) {
        throw new InvalidStateException("No se puede confirmar una cita que ya fue atendida.");
    }

    @Override
    public void cancelar(CitaMedica citaMedica) {
        throw new InvalidStateException("No se puede cancelar una cita que ya fue atendida.");
    }

    @Override
    public void iniciarAtencion(CitaMedica citaMedica) {
        throw new InvalidStateException("No se puede iniciar atencion de una cita que ya fue atendida.");
    }

    @Override
    public void finalizarAtencion(CitaMedica citaMedica) {
        throw new InvalidStateException("La cita ya fue atendida.");
    }
}