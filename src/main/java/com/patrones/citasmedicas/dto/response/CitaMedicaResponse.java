package com.patrones.citasmedicas.dto.response;

import java.time.LocalDateTime;

public class CitaMedicaResponse {

    private Long id;

    private Long pacienteId;
    private String nombrePaciente;
    private String documentoPaciente;
    private String telefonoPaciente;
    private String correoPaciente;

    private Long medicoId;
    private String nombreMedico;
    private String especialidadMedico;
    private String correoMedico;

    private LocalDateTime fechaHora;
    private String motivo;
    private String estado;
    private String observaciones;

    private String mensaje;

    public CitaMedicaResponse() {
    }

    public Long getId() {
        return id;
    }

    public Long getPacienteId() {
        return pacienteId;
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

    public String getNombreMedico() {
        return nombreMedico;
    }

    public String getEspecialidadMedico() {
        return especialidadMedico;
    }

    public String getCorreoMedico() {
        return correoMedico;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getEstado() {
        return estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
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

    public void setNombreMedico(String nombreMedico) {
        this.nombreMedico = nombreMedico;
    }

    public void setEspecialidadMedico(String especialidadMedico) {
        this.especialidadMedico = especialidadMedico;
    }

    public void setCorreoMedico(String correoMedico) {
        this.correoMedico = correoMedico;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}