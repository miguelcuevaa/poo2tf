package com.mycompany.proyectofinal.Controlador;

import java.sql.Timestamp;
import java.util.Random;

/**
 * Clase que simula la creación de citas desde la web de forma automática.
 * Extiende Thread para poder ejecutarse en paralelo al resto del sistema.
 */
public class SimuladorCitasWeb extends Thread {
    
    // Referencia al servicio de clínica para usar métodos como registrarCita
    private final ServiceClinica service;
    
    // Bandera para controlar si la simulación sigue activa
    private boolean activo = true;

    // Constructor: recibo la instancia del ServiceClinica
    public SimuladorCitasWeb(ServiceClinica service) {
        this.service = service;
    }

    // Método para detener la simulación desde otra parte del código
    public void detenerSimulacion() {
        this.activo = false; // Cambiamos la bandera, el while dejará de ejecutarse
    }

    /**
     * Método principal del Thread.
     * Aquí es donde se simula la reserva de citas automáticamente.
     */
    @Override
    public void run() {
        System.out.println("--- SIMULADOR WEB INICIADO ---");
        Random rand = new Random(); // Generador de números aleatorios para tiempos y otras simulaciones

        // Mientras la simulación esté activa, seguiremos creando citas
        while (activo) {
            try {
                // Simular un tiempo de espera aleatorio entre 5 y 10 segundos
                // rand.nextInt(5) genera un número entre 0 y 4, sumo 5 -> rango 5-9 segundos
                // Multiplico por 1000 para convertir a milisegundos
                Thread.sleep((rand.nextInt(5) + 5) * 1000);

                // Datos simulados para la cita
                // En un caso real se consultarían IDs válidos de la BD
                int pacienteId = 1; // Suponemos que ya existe este paciente
                int especialidadId = 1; // Suponemos que es Cardiología, por ejemplo
                // Obtenemos un médico disponible aleatoriamente de esa especialidad
                int medicoId = service.obtenerMedicoDisponible(especialidadId);

                // Si encontramos un médico válido, registramos la cita
                if (medicoId != -1) {
                    long ahora = System.currentTimeMillis(); // Obtengo el tiempo actual en milisegundos
                    // Genero una fecha futura para la cita: dentro de 24 horas (86400000 ms)
                    Timestamp fechaFutura = new Timestamp(ahora + 86400000);

                    System.out.println("[WEB] Usuario reservando cita desde la web...");
                    // Llamo al método registrarCita del ServiceClinica
                    boolean exito = service.registrarCita(pacienteId, especialidadId, medicoId, fechaFutura);

                    // Informo si la cita fue registrada correctamente
                    if (exito) {
                        System.out.println("[WEB] Cita Web registrada exitosamente.");
                    }
                }

            } catch (InterruptedException e) {
                // Si el Thread es interrumpido, capturo la excepción y aviso
                System.out.println("Simulador interrumpido.");
            } catch (Exception e) {
                // Capturo cualquier otra excepción que pueda ocurrir al registrar la cita
                System.out.println("Error en simulador web: " + e.getMessage());
            }
        }
    }
}
