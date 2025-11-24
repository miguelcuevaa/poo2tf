package com.mycompany.proyectofinal.Modelo;

import java.util.Calendar;
import java.util.Date;

/**
 * CitaCardiologia es una clase concreta que representa citas de Cardiología.
 * Hereda de Cita y aplica reglas específicas de disponibilidad.
 */
public class CitaCardiologia extends Cita {

    /**
     * Constructor por defecto
     * Inicializa la cita con valores predeterminados para Cardiología
     */
    public CitaCardiologia() {
        super(
            0, // citaId inicial
            0, // pacienteId inicial
            "", // nombrePaciente vacío
            "", // numeroDocumento vacío
            "", // numeroPoliza vacío
            0, // medicoId inicial
            "", // nombreMedico vacío
            "Cardiología", // nombreEspecialidad fijo
            0, // salaId inicial
            "Sala de Cardiología", // nombreSala fijo
            "Departamento de Medicina Interna", // departamento fijo
            new Date(), // fecha actual
            "Programada", // estado inicial
            "" // motivo vacío
        );
    }

    /**
     * Método que valida si la cita puede programarse
     * @return true si el día no es domingo, false si es domingo
     */
    @Override
    public boolean validarDisponibilidad() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fechaCita); // Convertimos la fecha a Calendar
        int dia = cal.get(Calendar.DAY_OF_WEEK); // Obtenemos el día de la semana
        return dia != Calendar.SUNDAY; // No se permite los domingos
    }
}
