/*
Esta clase MonitorAuditoria implementa la interfaz IObservadorCita.
Su función es actuar como un observador que recibe notificaciones cuando se crea una nueva cita.
En este caso, simplemente registra en consola un mensaje de auditoría con la fecha y detalles de la cita.
*/

package com.mycompany.proyectofinal.Controlador;

// Importo la clase Cita para acceder a los datos de la cita creada
import com.mycompany.proyectofinal.Modelo.Cita;

// Importo la interfaz de observador para poder implementar el método de notificación
import com.mycompany.proyectofinal.Modelo.IObservadorCita;

// Importo LocalDateTime para mostrar la fecha y hora de la auditoría
import java.time.LocalDateTime;

// Declaración de la clase MonitorAuditoria que implementa IObservadorCita
// Esto significa que debe definir el método notificarNuevaCita
public class MonitorAuditoria implements IObservadorCita {

    // Método que se ejecuta cada vez que se crea una nueva cita
    @Override
    public void notificarNuevaCita(Cita cita) {
        // Aquí simplemente imprimimos en consola un mensaje de auditoría
        // Se muestra la fecha y hora actual, el ID del médico y el estado inicial de la cita
        // Es rápido y se ejecuta en el mismo hilo o un hilo ligero
        System.out.println("[AUDITORIA " + LocalDateTime.now() + "] " +
                           "Cita registrada ID Médico: " + cita.getMedicoId() + 
                           " - Estado Inicial: " + cita.getEstado());
    }
}
