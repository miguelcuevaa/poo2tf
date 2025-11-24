/*
Esta clase RegistrarCitaService se encarga de la lógica de negocio relacionada con las citas y pacientes.
Actúa como un servicio que conecta la vista o el controlador con los repositorios de pacientes y citas.
Aquí manejamos el registro de pacientes, la creación de citas y la obtención de IDs de especialidades y médicos.
*/

package com.mycompany.proyectofinal.Controlador;

// Importo las clases necesarias para manejar pacientes, citas y conexiones a la base de datos
import com.mycompany.proyectofinal.Modelo.PacienteSQLServerRepository;
import com.mycompany.proyectofinal.Modelo.CitaSQLServerRepository;
import com.mycompany.proyectofinal.Modelo.Cita;
import com.mycompany.proyectofinal.Modelo.Conexion;

// Importo librerías de SQL para consultas y manejo de resultados
import java.sql.*;

// Importo librerías para manejo de fechas y formatos
import java.text.SimpleDateFormat;
import java.util.Date;

// Declaración de la clase RegistrarCitaService
public class RegistrarCitaService {

    // Instancias de repositorios para interactuar con la base de datos
    private final PacienteSQLServerRepository repoPaciente;
    private final CitaSQLServerRepository repoCita;

    // Constructor: inicializa los repositorios
    public RegistrarCitaService() {
        this.repoPaciente = new PacienteSQLServerRepository();
        this.repoCita = new CitaSQLServerRepository();
    }

    // Método para registrar un nuevo paciente
    // Recibe los datos como String y convierte la fecha a java.sql.Date para guardar en BD
    public int registrarNuevoPaciente(String nombre, String apellido, String fechaNacimientoStr,
                                      String genero, String correo, String telefono, String direccion) {
        try {
            // Definimos el formato esperado para la fecha de nacimiento
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            Date fechaUtil = formato.parse(fechaNacimientoStr);

            // Convertimos a java.sql.Date para insertarlo en la base de datos
            java.sql.Date fechaSQL = new java.sql.Date(fechaUtil.getTime());

            // Llamamos al repositorio para registrar el paciente
            return repoPaciente.registrarPaciente(nombre, apellido, fechaSQL, genero, correo, telefono, direccion);

        } catch (Exception e) {
            // Capturamos cualquier error y devolvemos -1 para indicar fallo
            System.out.println("Error al registrar paciente: " + e.getMessage());
            return -1;
        }
    }

    // Método para registrar una cita
    // Recibe IDs de médico y paciente, nombre del paciente, especialidad y fecha de la cita
    public boolean registrarCita(int medicoId, int pacienteId, String nombrePaciente,
                                 String especialidad, Date fechaCita) {

        // Creamos un objeto Cita anónimo
        // La implementación simple de validarDisponibilidad siempre devuelve true
        Cita cita = new Cita() {
            @Override
            public boolean validarDisponibilidad() {
                return true; 
            }
        };

        // Configuramos todos los datos de la cita
        cita.setPacienteId(pacienteId);
        cita.setNombrePaciente(nombrePaciente);
        cita.setNumeroDocumento("N/A");
        cita.setNumeroPoliza("N/A");
        cita.setMedicoId(medicoId);
        cita.setNombreMedico("Asignado automáticamente");
        cita.setNombreEspecialidad(especialidad);
        cita.setSalaId(5);
        cita.setNombreSala("Sala 1");
        cita.setNombreDepartamento("Consultorio General");
        cita.setFechaCita(fechaCita);
        cita.setEstado("Reservada");
        cita.setMotivo("Chequeo general");

        // Llamamos al repositorio para registrar la cita en la base de datos
        return repoCita.registrar(cita);
    }

    // Método para obtener el ID de una especialidad según su nombre
    public int obtenerEspecialidadId(String nombreEspecialidad) {
        int id = 0;
        Conexion conexion = new Conexion();
        try (Connection conn = conexion.establecerConexion();
             PreparedStatement stmt = conn.prepareStatement(
                 "SELECT EspecialidadId FROM Especialidades WHERE NombreEspecialidad = ? AND Activo = 1")) {

            // Asignamos el nombre de la especialidad al parámetro del PreparedStatement
            stmt.setString(1, nombreEspecialidad);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                // Obtenemos el ID de la especialidad
                id = rs.getInt("EspecialidadId");
            }
        } catch (Exception e) {
            System.out.println("Error SQL al obtener EspecialidadId: " + e.getMessage());
        }
        return id;
    }

    // Método para obtener un médico activo según el ID de la especialidad
    public int obtenerMedicoPorEspecialidadId(int especialidadId) {
        int medicoId = 0;
        Conexion conexion = new Conexion();
        try (Connection conn = conexion.establecerConexion();
             PreparedStatement stmt = conn.prepareStatement(
                 "SELECT TOP 1 MedicoId FROM Medicos WHERE EspecialidadId = ? AND Activo = 1")) {

            // Asignamos el ID de la especialidad al parámetro
            stmt.setInt(1, especialidadId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                // Obtenemos el ID del primer médico activo
                medicoId = rs.getInt("MedicoId");
            }
        } catch (Exception e) {
            System.out.println("Error SQL al buscar médico: " + e.getMessage());
        }
        return medicoId;
    }
}
