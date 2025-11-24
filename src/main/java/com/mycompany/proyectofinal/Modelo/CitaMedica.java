package com.mycompany.proyectofinal.Modelo;

import java.util.Date;

/**
 * CitaMedica representa una cita genérica del sistema.
 * Permite almacenar toda la información de la cita y validar su disponibilidad.
 */
public class CitaMedica extends Cita {

    /**
     * Constructor vacío
     * Permite crear una cita sin inicializar campos.
     */
    public CitaMedica() {
        super();
    }

    /**
     * Constructor completo
     * Inicializa todos los campos de la cita.
     */
    public CitaMedica(int citaId, int pacienteId, String nombrePaciente, String numeroDocumento, String numeroPoliza,
                      int medicoId, String nombreMedico, String nombreEspecialidad, int salaId,
                      String nombreSala, String nombreDepartamento, Date fechaCita, String estado, String motivo) {

        super(citaId, pacienteId, nombrePaciente, numeroDocumento, numeroPoliza,
              medicoId, nombreMedico, nombreEspecialidad, salaId,
              nombreSala, nombreDepartamento, fechaCita, estado, motivo);
    }

    /**
     * Valida si la cita está disponible.
     * Regla simple: la cita es válida si existe fecha y estado, y no está cancelada.
     */
    @Override
    public boolean validarDisponibilidad() {
        return fechaCita != null && estado != null && !estado.equalsIgnoreCase("Cancelada");
    }
}
