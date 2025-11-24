package com.mycompany.proyectofinal.Modelo;

/**
 * CitaFactory implementa el patrón Factory para generar objetos Cita
 * según la especialidad solicitada.
 */
public class CitaFactory {

    public static Cita generarCita(String especialidad) {
        // Si no se recibe especialidad, retornamos null
        if (especialidad == null) return null;

        // Usamos switch con toUpperCase para evitar problemas de mayúsculas/minúsculas
        switch (especialidad.toUpperCase()) {
            case "CARDIOLOGIA":
                return new CitaCardiologia(); // Subclase Cardiología
            case "PEDIATRIA":
                return new CitaPediatria(); // Subclase Pediatría
            case "DERMATOLOGIA":
                return new CitaDermatologia(); // Subclase Dermatología
            case "GINECOLOGIA":
                return new CitaGinecologia(); // Subclase Ginecología
            case "TRAUMATOLOGIA":
                return new CitaTraumatologia(); // Subclase Traumatología
            default:
                // Para cualquier otra especialidad no prevista, devuelve una clase genérica.
                return new CitaGenerica(especialidad);
        }
    }
}
