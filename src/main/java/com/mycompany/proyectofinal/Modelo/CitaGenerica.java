package com.mycompany.proyectofinal.Modelo;

import java.util.Date;

/**
 * CitaGenerica es una subclase flexible de Cita.
 * Se usa para especialidades que no tengan una clase específica.
 */
public class CitaGenerica extends Cita {

    /**
     * Constructor vacío
     * Inicializa la cita con valores genéricos para prueba o uso general.
     */
    public CitaGenerica() {
        super(
            0,          // citaId
            0,          // pacienteId
            "",         // nombrePaciente
            "",         // numeroDocumento
            "",         // numeroPoliza
            0,          // medicoId
            "",         // nombreMedico
            "General",  // nombreEspecialidad
            0,          // salaId
            "Sala General",           // nombreSala
            "Departamento General",   // nombreDepartamento
            new Date(), // fechaCita
            "Programada", // estado
            ""          // motivo
        );
    }

    /**
     * Constructor con especialidad
     * Permite asignar directamente el nombre de la especialidad.
     * @param especialidad Nombre de la especialidad
     */
    public CitaGenerica(String especialidad) {
        super(
            0, 
            0, 
            "", 
            "", 
            "", 
            0, 
            "", 
            especialidad,       // nombreEspecialidad dinámico
            0, 
            "Sala General", 
            "Departamento General", 
            new Date(), 
            "Programada", 
            ""
        );
    }

    /**
     * Método de disponibilidad
     * Siempre devuelve true porque las citas genéricas no tienen restricciones.
     */
    @Override
    public boolean validarDisponibilidad() {
        return true;
    }
}
