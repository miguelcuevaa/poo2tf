package com.mycompany.proyectofinal.Modelo;

// Yo defino la interfaz de un observador para citas
// Esto significa que cualquier clase que implemente IObservadorCita
// debe poder recibir notificaciones cuando se cree una nueva cita
public interface IObservadorCita {

    // Este método se llamará cada vez que se cree una nueva cita
    // Recibe como parámetro la cita que se acaba de registrar
    void notificarNuevaCita(Cita cita);
}
