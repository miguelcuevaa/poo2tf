package com.mycompany.proyectofinal.Modelo;

import java.util.Calendar;
import java.util.Date;

/**
 * CitaGinecologia es una subclase especializada de Cita.
 * Representa citas de ginecología con disponibilidad limitada hasta las 18:00.
 */
public class CitaGinecologia extends Cita {
    
    /**
     * Constructor
     * Inicializa la cita con valores específicos para ginecología.
     */
    public CitaGinecologia() {
        super(
            0, 0, "", "", "", 0, "", 
            "Ginecología",       // Especialidad
            0, 
            "Sala Ginecológica", // Sala
            "Departamento de Salud Femenina", // Departamento
            new Date(), 
            "Programada", 
            ""
        );
    }

    /**
     * Método de disponibilidad
     * Solo permite programar la cita antes de las 18 horas.
     */
    @Override
    public boolean validarDisponibilidad() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        int hora = cal.get(Calendar.HOUR_OF_DAY);
        return hora <= 18;
    }
}
