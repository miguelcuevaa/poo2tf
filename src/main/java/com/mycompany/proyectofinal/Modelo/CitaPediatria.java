package com.mycompany.proyectofinal.Modelo;

import java.util.Calendar;
import java.util.Date;

/**
 * CitaPediatria representa una cita específica de pediatría.
 * Aplica reglas de disponibilidad propias del área.
 */
public class CitaPediatria extends Cita {

    /**
     * Constructor
     * Inicializa la cita con valores por defecto de pediatría.
     */
    public CitaPediatria() {
        super(0, 0, "", "", "", 0, "", "Pediatría", 0,
              "Sala Pediátrica", "Departamento de Pediatría",
              new Date(), "Programada", "");
    }

    /**
     * Valida la disponibilidad de la cita.
     * Regla: solo permite reservas entre 08:00 y 16:00 horas.
     */
    @Override
    public boolean validarDisponibilidad() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        int hora = cal.get(Calendar.HOUR_OF_DAY);
        return hora >= 8 && hora <= 16;
    }
}
