/*
Esta clase GestorEventosClinica funciona como el "sujeto" en el patrón Observador.
Su objetivo es gestionar los observadores que necesitan ser notificados cuando se crean nuevas citas.
Usamos el patrón Singleton para asegurar que haya una sola instancia accesible desde cualquier parte del código.
*/

package com.mycompany.proyectofinal.Controlador;

// Importo la clase Cita porque necesito pasarla a los observadores cuando se crea una cita
import com.mycompany.proyectofinal.Modelo.Cita;

// Importo la interfaz de los observadores para poder notificarles
import com.mycompany.proyectofinal.Modelo.IObservadorCita;

// Importo ArrayList y List para manejar la lista de observadores
import java.util.ArrayList;
import java.util.List;

// Declaración de la clase GestorEventosClinica
// Esta clase actúa como el sujeto que mantiene y notifica a los observadores
public class GestorEventosClinica {

    // Instancia estática para implementar el patrón Singleton
    private static GestorEventosClinica instancia;

    // Lista que contiene todos los observadores suscritos
    private List<IObservadorCita> observadores;

    // Constructor privado
    // Lo hago privado para evitar que se creen múltiples instancias
    private GestorEventosClinica() {
        observadores = new ArrayList<>(); // Inicializo la lista de observadores
    }

    // Método para obtener la instancia única de GestorEventosClinica
    // Si no existe aún, la creo; si ya existe, devuelvo la misma
    public static GestorEventosClinica getInstancia() {
        if (instancia == null) {
            instancia = new GestorEventosClinica(); // Se crea la instancia única
        }
        return instancia; // Devuelvo la instancia
    }

    // Método para suscribir un observador
    // Agrega el observador a la lista para que reciba notificaciones
    public void suscribir(IObservadorCita observador) {
        observadores.add(observador);
    }

    // Método para desuscribir un observador
    // Remueve el observador de la lista para que deje de recibir notificaciones
    public void desuscribir(IObservadorCita observador) {
        observadores.remove(observador);
    }

    // Método para notificar a todos los observadores cuando se crea una nueva cita
    // Recorre la lista de observadores y llama al método notificarNuevaCita de cada uno
    public void notificarCitaCreada(Cita cita) {
        for (IObservadorCita obs : observadores) {
            obs.notificarNuevaCita(cita);
        }
    }
}
