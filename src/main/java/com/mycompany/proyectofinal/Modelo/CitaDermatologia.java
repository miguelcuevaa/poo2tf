package com.mycompany.proyectofinal.Modelo;

import java.util.Date;

/**
 * CitaDermatologia es una clase concreta que representa citas de Dermatología.
 * Hereda de Cita y aplica reglas específicas de disponibilidad para Dermatología.
 */
public class CitaDermatologia extends Cita {

    /**
     * Constructor por defecto
     * Inicializa la cita con valores predeterminados para Dermatología
     */
    public CitaDermatologia() {
        super(
            0, // citaId inicial
            0, // pacienteId inicial
            "", // nombrePaciente vacío
            "", // numeroDocumento vacío
            "", // numeroPoliza vacío
            0, // medicoId inicial
            "", // nombreMedico vacío
            "Dermatologia", // nombreEspecialidad fijo
            0, // salaId inicial
            "Sala Dermatologica", // nombreSala fijo
            "Departamento de Medicina General", // departamento fijo
            new Date(), // fecha actual
            "Programada", // estado inicial
            "" // motivo vacío
        );
    }

    /**
     * Método que valida si la cita puede programarse
     * @return true siempre, sin restricciones de días u horarios
     */
    @Override
    public boolean validarDisponibilidad() {
        return true; // Siempre disponible
    }
}
