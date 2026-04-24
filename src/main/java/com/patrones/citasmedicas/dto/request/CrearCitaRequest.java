package com.patrones.citasmedicas.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class CrearCitaRequest {

    @NotBlank(message = "El nombre del paciente es obligatorio")
    private String nombrePaciente;

    @NotBlank(message = "El documento del paciente es obligatorio")
    private String documentoPaciente;

    private String telefonoPaciente;

    @Email(message = "El correo del paciente no tiene un formato valido")
    private String correoPaciente;

    @NotNull(message = "El id del medico es obligatorio")
    private Long medicoId;

    @NotNull(message = "La fecha y hora de la cita es obligatoria")
    @Future(message = "La fecha y hora de la cita debe ser futura")
    private LocalDateTime fechaHora;

    @NotBlank(message = "El motivo de la cita es obligatorio")
    private String motivo;

    private String observaciones;

    public CrearCitaRequest() {
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public String getDocumentoPaciente() {
        return documentoPaciente;
    }

    public String getTelefonoPaciente() {
        return telefonoPaciente;
    }

    public String getCorreoPaciente() {
        return correoPaciente;
    }

    public Long getMedicoId() {
        return medicoId;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public void setDocumentoPaciente(String documentoPaciente) {
        this.documentoPaciente = documentoPaciente;
    }

    public void setTelefonoPaciente(String telefonoPaciente) {
        this.telefonoPaciente = telefonoPaciente;
    }

    public void setCorreoPaciente(String correoPaciente) {
        this.correoPaciente = correoPaciente;
    }

    public void setMedicoId(Long medicoId) {
        this.medicoId = medicoId;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}