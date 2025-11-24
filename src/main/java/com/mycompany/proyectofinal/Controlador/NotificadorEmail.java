/*
Esta clase NotificadorEmail implementa la interfaz IObservadorCita.
Su función es actuar como un observador que recibe notificaciones cuando se crea una nueva cita.
En este caso, simula el envío de un correo electrónico al paciente cada vez que se registra una cita.
*/

package com.mycompany.proyectofinal.Controlador;

// Importo la clase Cita para acceder a los datos de la cita
import com.mycompany.proyectofinal.Modelo.Cita;

// Importo la interfaz IObservadorCita para poder implementar el método de notificación
import com.mycompany.proyectofinal.Modelo.IObservadorCita;

// Declaración de la clase NotificadorEmail que implementa IObservadorCita
// Esto obliga a definir el método notificarNuevaCita
public class NotificadorEmail implements IObservadorCita {

    // Método que se ejecuta cada vez que se crea una nueva cita
    @Override
    public void notificarNuevaCita(Cita cita) {

        // Creamos un hilo anónimo para simular el envío de correo sin bloquear el hilo principal
        new Thread(() -> {
            try {
                // Mostramos en consola que estamos preparando el correo para el paciente
                System.out.println("[EMAIL] Preparando correo para: " + cita.getNombrePaciente() + "...");

                // Simulamos una latencia de red de 2 segundos
                Thread.sleep(2000); 

                // Una vez "enviado", imprimimos la confirmación del correo en consola
                System.out.println("[EMAIL] Enviado: Confirmación de cita en " + 
                                   cita.getNombreEspecialidad() + " para el " + cita.getFechaCita());
            } catch (InterruptedException e) {
                // Capturo la excepción si el hilo es interrumpido
                e.printStackTrace();
            }
        }).start(); // Iniciamos el hilo
    }
}
