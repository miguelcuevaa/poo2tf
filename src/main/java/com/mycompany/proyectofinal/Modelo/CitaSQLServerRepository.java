package com.mycompany.proyectofinal.Modelo;

import com.mycompany.proyectofinal.Modelo.Cita;
import com.mycompany.proyectofinal.Modelo.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;

// Yo soy responsable de interactuar directamente con la base de datos SQL Server
// para todo lo relacionado con las citas médicas.
public class CitaSQLServerRepository {

    // Uso la clase Conexion para poder abrir y cerrar conexiones a la base de datos.
    private final Conexion conexion;

    // Constructor: al crear un objeto de esta clase, automáticamente instancio mi objeto de conexión.
    public CitaSQLServerRepository() {
        this.conexion = new Conexion();
    }

    // Este método registra una cita en la base de datos.
    // Recibe un objeto Cita y devuelve true si la inserción fue exitosa.
    public boolean registrar(Cita cita) {
        // Defino mi sentencia SQL para insertar una nueva cita.
        // Todos los campos de la tabla Citas están siendo usados.
        String sql = "INSERT INTO Citas (CitaId, PacienteId, MedicoId, SalaId, FechaCita, Estado, Motivo) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        // Uso try-with-resources para asegurarme de cerrar la conexión y el PreparedStatement automáticamente.
        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Mapeo los valores del objeto Cita a los parámetros de la sentencia SQL.
            ps.setInt(1, cita.getCitaId());
            ps.setInt(2, cita.getPacienteId());
            ps.setInt(3, cita.getMedicoId());
            ps.setInt(4, cita.getSalaId());

            // La fecha de la cita se convierte a java.sql.Timestamp para que SQL Server la acepte.
            ps.setTimestamp(5, new Timestamp(cita.getFechaCita().getTime()));

            // Estado de la cita: Reservada, Cancelada, etc.
            ps.setString(6, cita.getEstado());

            // Motivo de la cita, opcional
            ps.setString(7, cita.getMotivo());

            // Ejecuto la sentencia SQL. executeUpdate devuelve el número de filas afectadas.
            int filas = ps.executeUpdate();

            // Si filas > 0, la inserción fue exitosa, retorno true.
            return filas > 0;

        } catch (Exception e) {
            // Si ocurre algún error, lo muestro por consola y retorno false.
            System.out.println("Error SQL al registrar cita: " + e.getMessage());
            return false;
        }
    }

}
