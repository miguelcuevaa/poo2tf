package com.mycompany.proyectofinal.Modelo;

import com.mycompany.proyectofinal.Modelo.Cita;
import java.util.Date;

// Yo represento una cita específica de Traumatología en el sistema
// y tengo reglas propias sobre la disponibilidad.
public class CitaTraumatologia extends Cita {

    // Uso un contador estático para controlar cuántas citas de Traumatología
    // se han registrado en el día. Al ser estático, su valor se comparte entre todas las instancias.
    private static int contadorCitas = 0;

    // Constructor: cuando creo una cita de Traumatología, inicializo los campos heredados de Cita
    // con valores por defecto para esta especialidad (nombre de sala, departamento, estado, etc.).
    public CitaTraumatologia() {
        super(
            0, // citaId inicial 0, se asignará al guardar
            0, // pacienteId, se asignará al registrar
            "", // nombrePaciente, se asignará
            "", // numeroDocumento
            "", // numeroPoliza
            0, // medicoId, se asignará según disponibilidad
            "", // nombreMedico
            "Traumatología", // nombreEspecialidad fijo
            0, // salaId, se asignará según disponibilidad
            "Sala de Traumatología", // nombreSala fijo
            "Departamento de Rehabilitación", // nombreDepartamento fijo
            new Date(), // fechaCita por defecto (puede cambiarse)
            "Programada", // estado inicial
            "" // motivo, opcional
        );
    }

    // Método para validar si todavía hay disponibilidad
    // En Traumatología, permito como máximo 10 citas por día.
    @Override
    public boolean validarDisponibilidad() {
        return contadorCitas < 10;
    }

    // Método para registrar la cita en memoria y aumentar el contador
    // Cada vez que se registre una cita de Traumatología, el contador aumenta en 1.
    public void registrarCita() {
        contadorCitas++;
    }

}
