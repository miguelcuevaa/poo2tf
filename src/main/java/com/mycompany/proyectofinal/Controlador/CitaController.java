/*
Esta clase CitaController sirve como intermediaria entre la vista y los servicios de citas.
Aquí centralizo las operaciones principales como registrar, modificar, eliminar y listar citas.
La idea es que la vista no llame directamente a los servicios o repositorios, sino que pase
por este controlador.
*/

package com.mycompany.proyectofinal.Controlador;

// Importo la clase que maneja las consultas SQL para las citas
import com.mycompany.proyectofinal.Modelo.CitaSQLServerRepository;

// Importo la clase Date para manejar fechas de las citas
import java.util.Date;

// Declaración de la clase CitaController
public class CitaController {

    // Instancia del servicio para registrar nuevas citas
    private final RegistrarCitaService registrarService;

    // Instancia del servicio para modificar, eliminar y listar citas
    private final ModificarCitasService modificarService;

    // Repositorio que maneja la conexión y operaciones con SQL Server
    private final CitaSQLServerRepository citaRepo;

    // Constructor de la clase
    // Aquí inicializo los servicios y el repositorio para poder usarlos en los métodos
    public CitaController() {
        registrarService = new RegistrarCitaService(); // Inicializo el servicio de registro
        modificarService = new ModificarCitasService(); // Inicializo el servicio de modificación
        citaRepo = new CitaSQLServerRepository(); // Inicializo el repositorio para acceder a la base de datos
    }

    // Método para registrar una nueva cita
    // Recibe los datos del médico, paciente, especialidad y fecha
    // Devuelve true si la cita se registró correctamente
    public boolean registrarCita(int medicoId, int pacienteId, String nombrePaciente,
                                 String especialidad, Date fechaCita) {
        return registrarService.registrarCita(medicoId, pacienteId, nombrePaciente, especialidad, fechaCita);
    }

    // Método para modificar una cita existente
    // Recibe todos los datos necesarios para actualizar la cita en la base de datos
    public void modificarCita(int idCita, String pacienteId, String medicoId, String salaId,
                              String estado, String motivo, String fecha) {
        modificarService.modificarCita(idCita, pacienteId, medicoId, salaId, estado, motivo, fecha);
    }

    // Método para eliminar una cita
    // Recibe el ID de la cita a eliminar
    public void eliminarCita(int id) {
        modificarService.eliminarCita(id);
    }

    // Método para listar todas las citas
    // Muestra las citas existentes a través del servicio de modificación
    public void listarCitas() {
        modificarService.mostrarCitas();
    }

    // Método para ver una cita específica por su ID
    // Permite obtener los detalles de una sola cita
    public void verCitaPorId(int id) {
        modificarService.verCitaPorId(id);
    }
}
