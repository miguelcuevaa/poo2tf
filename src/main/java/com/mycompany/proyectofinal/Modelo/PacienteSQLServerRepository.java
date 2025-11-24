package com.mycompany.proyectofinal.Modelo;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// Esta clase implementa la interfaz IPacienteRepository para manejar pacientes usando SQL Server
// Contiene métodos para registrar pacientes, obtener todos los pacientes y exportarlos a TXT
public class PacienteSQLServerRepository implements IPacienteRepository {

    private final Conexion conexion; // Objeto de conexión a la base de datos

    // Constructor inicializa la conexión
    public PacienteSQLServerRepository() {
        this.conexion = new Conexion();
    }

    // Método para registrar un paciente en la base de datos
    // Devuelve el ID generado si el registro fue exitoso, -1 si hay error
    @Override
    public int registrarPaciente(String nombre, String apellido, Date fechaNacimiento,
                                 String genero, String correo, String telefono, String direccion) {

        // SQL para insertar paciente en la tabla
        String sql = "INSERT INTO Pacientes (Nombre, Apellido, FechaNacimiento, Genero, Correo, Telefono, Direccion) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        // Try-with-resources asegura que la conexión y statement se cierren automáticamente
        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            // Seteamos los valores de cada campo en el PreparedStatement
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setDate(3, fechaNacimiento);
            ps.setString(4, genero);
            ps.setString(5, correo);
            ps.setString(6, telefono);
            ps.setString(7, direccion);

            int filas = ps.executeUpdate(); // Ejecuta la inserción y devuelve el número de filas afectadas

            if (filas > 0) { // Si se insertó correctamente
                try (ResultSet rs = ps.getGeneratedKeys()) { // Obtenemos la llave generada automáticamente
                    if (rs.next()) {
                        return rs.getInt(1); // Devuelve el ID del paciente insertado
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Error SQL al registrar paciente: " + e.getMessage());
        }

        return -1; // Si hubo error, devolvemos -1
    }

    // Método que obtiene todos los pacientes de la base de datos
    // Devuelve una lista de strings con formato "ID - Nombre Apellido"
    @Override
    public List<String> obtenerTodosPacientes() {
        List<String> pacientes = new ArrayList<>();
        String sql = "SELECT PacienteId, Nombre, Apellido FROM Pacientes";

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Iteramos el resultado y agregamos a la lista
            while (rs.next()) {
                int id = rs.getInt("PacienteId");
                String nombre = rs.getString("Nombre");
                String apellido = rs.getString("Apellido");
                pacientes.add(id + " - " + nombre + " " + apellido);
            }

        } catch (Exception e) {
            System.out.println("Error SQL al obtener pacientes: " + e.getMessage());
        }

        return pacientes;
    }

    // Método para exportar todos los pacientes a un archivo TXT
    // Devuelve la ruta del archivo generado o null si ocurre un error
    @Override
    public String exportarPacientesATXT() {
        List<String> pacientes = obtenerTodosPacientes(); // Obtenemos la lista de pacientes
        if (pacientes == null || pacientes.isEmpty()) {
            System.out.println("No hay pacientes para exportar.");
            return null;
        }

        // Formato del archivo: pacientes_backup_YYYY-MM-DD.txt
        String fecha = LocalDate.now().format(DateTimeFormatter.ISO_DATE);
        String nombreArchivo = "pacientes_backup_" + fecha + ".txt";

        try (FileWriter fw = new FileWriter(nombreArchivo);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            // Encabezado del backup
            out.println("Backup de pacientes - " + fecha);
            out.println("=======================================");
            for (String p : pacientes) {
                out.println(p); // Escribimos cada paciente en una línea
            }
            out.flush();
            System.out.println("Backup TXT generado: " + nombreArchivo);
            return nombreArchivo;

        } catch (Exception e) {
            System.out.println("Error al generar backup TXT: " + e.getMessage());
            return null;
        }
    }
}
