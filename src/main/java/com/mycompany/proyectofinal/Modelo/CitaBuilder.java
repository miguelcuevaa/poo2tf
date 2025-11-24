package com.mycompany.proyectofinal.Modelo;

import java.util.Date;

/**
 * CitaBuilder aplica el patrón Builder para modificar objetos Cita de forma fluida.
 * Permite encadenar métodos y construir un objeto actualizado sin necesidad de usar
 * múltiples setters dispersos o un constructor largo.
 */
public class CitaBuilder {

    private Cita cita; // Referencia al objeto Cita que vamos a modificar

    /**
     * Constructor del Builder
     * @param cita Objeto Cita existente que se quiere modificar
     */
    public CitaBuilder(Cita cita) {
        this.cita = cita;
    }

    // --- Métodos de modificación (encadenables) ---
    public CitaBuilder setCitaId(int citaId) {
        cita.setCitaId(citaId);
        return this; // Devuelve el builder para encadenar más métodos
    }

    public CitaBuilder setPacienteId(int pacienteId) {
        cita.setPacienteId(pacienteId);
        return this;
    }

    public CitaBuilder setNombrePaciente(String nombrePaciente) {
        cita.setNombrePaciente(nombrePaciente);
        return this;
    }

    public CitaBuilder setNumeroDocumento(String numeroDocumento) {
        cita.setNumeroDocumento(numeroDocumento);
        return this;
    }

    public CitaBuilder setNumeroPoliza(String numeroPoliza) {
        cita.setNumeroPoliza(numeroPoliza);
        return this;
    }

    public CitaBuilder setMedicoId(int medicoId) {
        cita.setMedicoId(medicoId);
        return this;
    }

    public CitaBuilder setNombreMedico(String nombreMedico) {
        cita.setNombreMedico(nombreMedico);
        return this;
    }

    public CitaBuilder setNombreEspecialidad(String nombreEspecialidad) {
        cita.setNombreEspecialidad(nombreEspecialidad);
        return this;
    }

    public CitaBuilder setSalaId(int salaId) {
        cita.setSalaId(salaId);
        return this;
    }

    public CitaBuilder setNombreSala(String nombreSala) {
        cita.setNombreSala(nombreSala);
        return this;
    }

    public CitaBuilder setNombreDepartamento(String nombreDepartamento) {
        cita.setNombreDepartamento(nombreDepartamento);
        return this;
    }

    public CitaBuilder setFechaCita(Date fechaCita) {
        cita.setFechaCita(fechaCita);
        return this;
    }

    public CitaBuilder setEstado(String estado) {
        cita.setEstado(estado);
        return this;
    }

    public CitaBuilder setMotivo(String motivo) {
        cita.setMotivo(motivo);
        return this;
    }

    /**
     * Método final que devuelve el objeto Cita ya modificado.
     * Se puede usar después de encadenar varios setters.
     * @return objeto Cita actualizado
     */
    public Cita build() {
        return cita;
    }
}
