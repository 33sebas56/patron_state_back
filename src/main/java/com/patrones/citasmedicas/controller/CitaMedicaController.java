package com.patrones.citasmedicas.controller;

import com.patrones.citasmedicas.dto.request.ActualizarCitaRequest;
import com.patrones.citasmedicas.dto.request.CrearCitaRequest;
import com.patrones.citasmedicas.dto.response.CitaMedicaResponse;
import com.patrones.citasmedicas.service.CitaMedicaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/citas")
public class CitaMedicaController {

    private final CitaMedicaService citaMedicaService;

    public CitaMedicaController(CitaMedicaService citaMedicaService) {
        this.citaMedicaService = citaMedicaService;
    }

    @PostMapping
    public ResponseEntity<CitaMedicaResponse> crearCita(@Valid @RequestBody CrearCitaRequest request) {
        CitaMedicaResponse response = citaMedicaService.crearCita(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CitaMedicaResponse>> listarCitas() {
        List<CitaMedicaResponse> response = citaMedicaService.listarCitas();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaMedicaResponse> buscarCitaPorId(@PathVariable Long id) {
        CitaMedicaResponse response = citaMedicaService.buscarCitaPorId(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CitaMedicaResponse> actualizarCita(@PathVariable Long id,
                                                             @Valid @RequestBody ActualizarCitaRequest request) {
        CitaMedicaResponse response = citaMedicaService.actualizarCita(id, request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/confirmar")
    public ResponseEntity<CitaMedicaResponse> confirmarCita(@PathVariable Long id) {
        CitaMedicaResponse response = citaMedicaService.confirmarCita(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<CitaMedicaResponse> cancelarCita(@PathVariable Long id) {
        CitaMedicaResponse response = citaMedicaService.cancelarCita(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/iniciar-atencion")
    public ResponseEntity<CitaMedicaResponse> iniciarAtencion(@PathVariable Long id) {
        CitaMedicaResponse response = citaMedicaService.iniciarAtencion(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/finalizar-atencion")
    public ResponseEntity<CitaMedicaResponse> finalizarAtencion(@PathVariable Long id) {
        CitaMedicaResponse response = citaMedicaService.finalizarAtencion(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCita(@PathVariable Long id) {
        citaMedicaService.eliminarCita(id);
        return ResponseEntity.noContent().build();
    }
}