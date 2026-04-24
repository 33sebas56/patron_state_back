package com.patrones.citasmedicas.state;

import com.patrones.citasmedicas.model.CitaMedica;

public interface EstadoCita {

    void confirmar(CitaMedica citaMedica);

    void cancelar(CitaMedica citaMedica);

    void iniciarAtencion(CitaMedica citaMedica);

    void finalizarAtencion(CitaMedica citaMedica);
}