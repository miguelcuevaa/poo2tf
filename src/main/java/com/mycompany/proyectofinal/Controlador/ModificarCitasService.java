/*
Esta clase ModificarCitasService se encarga de todas las operaciones relacionadas
con la modificación, eliminación y visualización de citas en la base de datos.
Aquí centralizo la lógica SQL para no mezclarla con la vista ni con el controlador.
*/

package com.mycompany.proyectofinal.Controlador;

// Importo la clase de conexión para acceder a la base de datos
import com.mycompany.proyectofinal.Modelo.Conexion;

// Importo java.sql para manejar conexiones, sentencias y resultados
import java.sql.*;

// Declaración de la clase ModificarCitasService
// Esta clase se encarga de ejecutar consultas SQL relacionadas con las citas
public class ModificarCitasService {

    // Método para mostrar todas las citas de la base de datos
    // Uso Statement porque no hay parámetros dinámicos, solo ejecuto un SELECT simple
    public void mostrarCitas() {
        String sql = "SELECT * FROM Citas"; // Defino la consulta SQL
        try (Connection conn = new Conexion().establecerConexion(); // Abro la conexión
             Statement stmt = conn.createStatement();               // Creo la sentencia
             ResultSet rs = stmt.executeQuery(sql)) {               // Ejecuto la consulta

            System.out.println("\n===== LISTADO DE CITAS =====");
            while (rs.next()) { // Recorro los resultados fila por fila
                System.out.println("CitaId: " + rs.getInt("CitaId") +
                        " | PacienteId: " + rs.getInt("PacienteId") +
                        " | MedicoId: " + rs.getInt("MedicoId") +
                        " | SalaId: " + rs.getInt("SalaId") +
                        " | EspecialidadId: " + rs.getInt("EspecialidadId") +
                        " | FechaCita: " + rs.getTimestamp("FechaCita") +
                        " | Estado: " + rs.getString("Estado") +
                        " | Motivo: " + rs.getString("Motivo")); // Imprimo todos los campos de la fila
            }
        } catch (SQLException e) { // Capturo errores de SQL
            System.out.println("Error al mostrar citas: " + e.getMessage());
        }
    }

    // Método para modificar una cita existente
    // Uso PreparedStatement para prevenir inyecciones SQL y para poder pasar parámetros dinámicos
    public void modificarCita(int idCita, String pacienteId, String medicoId, String salaId,
                              String estado, String motivo, String fecha) {
        String sql = "UPDATE Citas SET PacienteId=?, MedicoId=?, SalaId=?, Estado=?, Motivo=?, FechaCita=? WHERE CitaId=?";
        try (Connection conn = new Conexion().establecerConexion(); // Abro la conexión
             PreparedStatement pstmt = conn.prepareStatement(sql)) { // Preparo la sentencia con parámetros

            pstmt.setString(1, pacienteId); // Asigno el valor del paciente
            pstmt.setString(2, medicoId);   // Asigno el valor del médico
            pstmt.setString(3, salaId);     // Asigno el valor de la sala
            pstmt.setString(4, estado);     // Asigno el estado de la cita
            pstmt.setString(5, motivo);     // Asigno el motivo
            pstmt.setString(6, fecha);      // Asigno la fecha
            pstmt.setInt(7, idCita);        // Especifico la cita a modificar

            int filas = pstmt.executeUpdate(); // Ejecuto la actualización
            if (filas > 0) { // Si se modificó al menos una fila
                System.out.println("Cita modificada correctamente.");
            } else { // Si no se encontró la cita
                System.out.println("No se encontró ninguna cita con ese ID.");
            }
        } catch (SQLException e) { // Capturo errores SQL
            System.out.println("Error al modificar cita: " + e.getMessage());
        }
    }

    // Método para eliminar una cita por su ID
    public void eliminarCita(int idCita) {
        String sql = "DELETE FROM Citas WHERE CitaId=?";
        try (Connection conn = new Conexion().establecerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idCita); // Paso el ID de la cita a eliminar
            int filas = pstmt.executeUpdate(); // Ejecuto la eliminación

            if (filas > 0) { // Si se eliminó correctamente
                System.out.println("Cita eliminada correctamente.");
            } else { // Si no se encontró la cita
                System.out.println("No se encontró ninguna cita con ese ID.");
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar cita: " + e.getMessage());
        }
    }

    // Método para ver los detalles de una cita específica
    public void verCitaPorId(int idCita) {
        String sql = "SELECT * FROM Citas WHERE CitaId = ?";
        try (Connection conn = new Conexion().establecerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idCita); // Paso el ID de la cita
            ResultSet rs = pstmt.executeQuery(); // Ejecuto la consulta
            if (rs.next()) { // Si la cita existe
                System.out.println("\n===== DETALLES DE LA CITA =====");
                System.out.println("CitaId: " + rs.getInt("CitaId"));
                System.out.println("PacienteId: " + rs.getInt("PacienteId"));
                System.out.println("MedicoId: " + rs.getInt("MedicoId"));
                System.out.println("SalaId: " + rs.getInt("SalaId"));
                System.out.println("EspecialidadId: " + rs.getInt("EspecialidadId"));
                System.out.println("FechaCita: " + rs.getTimestamp("FechaCita"));
                System.out.println("Estado: " + rs.getString("Estado"));
                System.out.println("Motivo: " + rs.getString("Motivo"));
            } else { // Si no se encontró la cita
                System.out.println("No se encontró ninguna cita con ese ID.");
            }
        } catch (SQLException e) { // Capturo errores SQL
            System.out.println("Error al buscar la cita: " + e.getMessage());
        }
    }
}
