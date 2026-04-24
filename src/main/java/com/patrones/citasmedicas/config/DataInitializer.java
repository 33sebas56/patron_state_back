package com.patrones.citasmedicas.config;

import com.patrones.citasmedicas.model.Medico;
import com.patrones.citasmedicas.repository.MedicoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MedicoRepository medicoRepository;

    public DataInitializer(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    @Override
    public void run(String... args) {
        if (medicoRepository.count() == 0) {
            medicoRepository.save(new Medico("Laura Martinez", "Medicina General", "laura.martinez@clinica.com"));
            medicoRepository.save(new Medico("Carlos Ramirez", "Cardiologia", "carlos.ramirez@clinica.com"));
            medicoRepository.save(new Medico("Ana Gomez", "Pediatria", "ana.gomez@clinica.com"));
            medicoRepository.save(new Medico("Jorge Torres", "Dermatologia", "jorge.torres@clinica.com"));
        }
    }
}