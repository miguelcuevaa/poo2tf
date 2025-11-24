package com.mycompany.proyectofinal.Controlador;

import LogicaCircular.ModelarGraficaCircular;
import LogicaGraficoBarras.ModeloGrafica;
import com.mycompany.proyectofinal.Modelo.*;

import java.awt.Color;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ServiceClinica {

    // Conexión a la base de datos
    private final Conexion conexion = new Conexion();

    // Repositorio de pacientes para delegar operaciones como exportar a TXT
    private final IPacienteRepository pacienteRepo;

    // Repositorio de citas en TXT, usado para guardar o exportar citas
    private final ICitaRepository citaRepoTXT;

    // Constructor donde inicializo los repositorios
    public ServiceClinica() {
        this.pacienteRepo = new PacienteSQLServerRepository();
        this.citaRepoTXT = new CitaRepositoryTXT();
    }

    // Método para exponer la conexión a la Vista
    public Conexion getConexion() {
        return conexion;
    }

    // Método para registrar un paciente y devolver su ID
    public int registrarPaciente(String nombre, String apellido, Date fechaNac, String genero,
                                 String correo, String telefono, String direccion) {
        int pacienteId = -1; // Valor por defecto en caso de error
        String sql = """
                INSERT INTO Pacientes (Nombre, Apellido, FechaNacimiento, Genero, Correo, Telefono, Direccion)
                OUTPUT INSERTED.PacienteId
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        // Uso try-with-resources para cerrar recursos automáticamente
        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Asigno los valores al PreparedStatement para evitar inyección SQL
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setDate(3, fechaNac);
            ps.setString(4, genero);
            ps.setString(5, correo);
            ps.setString(6, telefono);
            ps.setString(7, direccion);

            // Ejecuto la consulta y obtengo el ID generado
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                pacienteId = rs.getInt(1); // ID generado por la base de datos
                System.out.println("Paciente registrado con ID: " + pacienteId);
            }

        } catch (SQLException e) {
            // Si ocurre un error, lo muestro
            System.out.println("Error SQL al registrar paciente: " + e.getMessage());
        }
        return pacienteId; // Retorno el ID del paciente
    }

    // Método para obtener todos los pacientes con ID y nombre completo
    public List<String> obtenerTodosPacientes() {
        List<String> pacientes = new ArrayList<>();
        String sql = "SELECT PacienteId, Nombre, Apellido FROM Pacientes";

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("PacienteId");
                String nombre = rs.getString("Nombre");
                String apellido = rs.getString("Apellido");
                // Agrego a la lista en formato "ID - Nombre Apellido"
                pacientes.add(id + " - " + nombre + " " + apellido);
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener pacientes: " + e.getMessage());
        }

        return pacientes;
    }

    // Método para exportar pacientes a TXT usando el repositorio
    public String exportarPacientesTXT() {
        return pacienteRepo.exportarPacientesATXT();
    }

    // Método para obtener todas las especialidades de la base de datos
    public List<String> obtenerTodasEspecialidades() {
        List<String> especialidades = new ArrayList<>();
        String sql = "SELECT NombreEspecialidad FROM Especialidades";

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                especialidades.add(rs.getString("NombreEspecialidad"));
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener especialidades: " + e.getMessage());
        }

        return especialidades;
    }

    // Obtener ID de especialidad por nombre
    public int obtenerEspecialidadId(String nombreEspecialidad) {
        int id = -1;
        String sql = "SELECT EspecialidadId FROM Especialidades WHERE NombreEspecialidad = ?";

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombreEspecialidad);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                id = rs.getInt("EspecialidadId");
            }

        } catch (SQLException e) {
            System.out.println("Error SQL al obtener EspecialidadId: " + e.getMessage());
        }
        return id;
    }

    // Obtener médico disponible de manera aleatoria por especialidad
    public int obtenerMedicoDisponible(int especialidadId) {
        int id = -1;
        String sql = """
                SELECT TOP 1 MedicoId
                FROM Medicos
                WHERE EspecialidadId = ?
                ORDER BY NEWID()
                """;

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, especialidadId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                id = rs.getInt("MedicoId");
            }

        } catch (SQLException e) {
            System.out.println("Error SQL al obtener médico disponible: " + e.getMessage());
        }
        return id;
    }

    // Registrar una cita
    public boolean registrarCita(int pacienteId, int especialidadId, int medicoId, Timestamp fechaCita) {
        // 1. Lógica de negocio: Buscar sala.
        int salaId = obtenerSalaDisponible(fechaCita);
        if (salaId == -1) {
            System.out.println("No hay salas disponibles para la fecha");
            return false;
        }
        
        // 2. Insertar cita a la BD.
        String sql = """
        INSERT INTO Citas (PacienteId, EspecialidadId, MedicoId, FechaCita, SalaId, Estado)
        VALUES (?, ?, ?, ?, ?, 'Reservada')
        """;

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pacienteId);
            ps.setInt(2, especialidadId);
            ps.setInt(3, medicoId);
            ps.setTimestamp(4, fechaCita);
            ps.setInt(5, salaId);
            
            // 3. Ejecución de la inserción.
            int filas = ps.executeUpdate();
            
            // 4. Si la inserción fue exitosa (filas > 0)
            if (filas > 0) {
                
                // --- INTEGRACIÓN PATRÓN OBSERVER ---
                // Creamos un objeto Cita temporal con los datos que tenemos a la mano.
                // Esto es necesario para pasárselo a los observadores.
                // Notificamos a Email y Auditoría
                Cita citaNotificacion = new CitaGenerica(); 
                citaNotificacion.setPacienteId(pacienteId);
                citaNotificacion.setMedicoId(medicoId);
                citaNotificacion.setFechaCita(fechaCita);
                citaNotificacion.setNombreEspecialidad("ID: " + especialidadId);
                citaNotificacion.setEstado("Reservada");
                
                // LLAMADA CLAVE: Obtenemos el Gestor y le decimos "Notifica esto".
                // Aquí es donde el Service se comunica con el "mundo exterior" sin conocerlo
                GestorEventosClinica.getInstancia().notificarCitaCreada(citaNotificacion);
                
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.out.println("Error SQL al registrar cita: " + e.getMessage());
            return false;
        }
    }

    // Cancelar una cita cambiando su estado
    public boolean cancelarCita(int citaId) {
        String sql = "UPDATE Citas SET Estado='Cancelada' WHERE CitaId=?";
        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, citaId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al cancelar cita: " + e.getMessage());
            return false;
        }
    }

    // Obtener una sala disponible para la fecha de la cita
    public int obtenerSalaDisponible(Timestamp fechaCita) {
        int salaId = -1;
        // Busca salas (s) que NO tengan una cita (c) en esa fecha.
        String sql = """
        SELECT TOP 1 s.SalaId
        FROM Salas s
        LEFT JOIN Citas c ON s.SalaId = c.SalaId AND c.FechaCita = ?
        WHERE c.CitaId IS NULL
        ORDER BY s.SalaId
        """;

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setTimestamp(1, fechaCita);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                salaId = rs.getInt("SalaId");
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener sala disponible: " + e.getMessage());
        }

        return salaId;
    }

    // Modificar o eliminar una cita (estado y motivo)
    public boolean modificarOEliminarCita(int citaId, String estado, String motivo) {
        String sql = "UPDATE Citas SET Estado=?, Motivo=? WHERE CitaId=?";
        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, estado);
            ps.setString(2, motivo);
            ps.setInt(3, citaId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al modificar cita: " + e.getMessage());
            return false;
        }
    }

    // Cargar todas las citas desde la base de datos al repositorio TXT
    public void cargarCitasDesdeBD() {
        String sql = "SELECT CitaId, PacienteId, EspecialidadId, MedicoId, FechaCita, SalaId, Estado, Motivo FROM Citas";

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cita c = new CitaMedica();
                c.setCitaId(rs.getInt("CitaId"));
                c.setPacienteId(rs.getInt("PacienteId"));
                c.setMedicoId(rs.getInt("MedicoId"));
                c.setSalaId(rs.getInt("SalaId"));
                c.setNombreEspecialidad(rs.getString("EspecialidadId")); // Ajuste según modelo
                c.setFechaCita(rs.getDate("FechaCita"));
                c.setEstado(rs.getString("Estado"));
                c.setMotivo(rs.getString("Motivo"));

                // Guardar en TXT
                citaRepoTXT.guardar(c);
            }

            System.out.println("Citas cargadas desde BD al repositorio TXT");

        } catch (SQLException e) {
            System.out.println("Error al cargar citas: " + e.getMessage());
        }
    }

    // Exportar todas las citas a TXT
    public String exportarCitasTXT() {
        try {
            cargarCitasDesdeBD(); // Primero cargamos los datos
            String nombreArchivo = "backup_citas_" + java.time.LocalDate.now() + ".txt";
            boolean exito = citaRepoTXT.exportarCitasATxt(nombreArchivo);
            if (exito) {
                return nombreArchivo;
            }
        } catch (Exception e) {
            System.out.println("Error exportando citas: " + e.getMessage());
        }
        return null;
    }

    // Obtener datos para gráfico de barras (conteo de citas por mes y estado)
    public List<ModeloGrafica> getDatosGraficoBarras() {
        List<ModeloGrafica> listaDatos = new ArrayList<>();
        String sql = """
            SELECT
                FORMAT(FechaCita, 'MMMM', 'es-ES') AS Mes,
                MONTH(FechaCita) AS MesNum,
                SUM(CASE WHEN Estado = 'Reservada' THEN 1 ELSE 0 END) AS Reservadas,
                SUM(CASE WHEN Estado = 'Cancelada' THEN 1 ELSE 0 END) AS Canceladas,
                SUM(CASE WHEN Estado NOT IN ('Reservada', 'Cancelada') THEN 1 ELSE 0 END) AS Otros
            FROM Citas
            GROUP BY FORMAT(FechaCita, 'MMMM', 'es-ES'), MONTH(FechaCita)
            ORDER BY MesNum;
        """;

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String mes = rs.getString("Mes");
                double reservadas = rs.getDouble("Reservadas");
                double canceladas = rs.getDouble("Canceladas");
                double otros = rs.getDouble("Otros");
                listaDatos.add(new ModeloGrafica(mes, reservadas, canceladas, otros));
            }

        } catch (SQLException e) {
            System.out.println("Error SQL al obtener datos para gráfico de barras: " + e.getMessage());
        }
        return listaDatos;
    }

    // Obtener datos para gráfico circular (citas por especialidad)
    public List<ModelarGraficaCircular> getDatosGraficoCircular() {
        List<ModelarGraficaCircular> listaDatos = new ArrayList<>();
        Random rand = new Random();
        String sql = """
            SELECT
                E.NombreEspecialidad,
                COUNT(C.CitaId) AS Total
            FROM Citas C
            INNER JOIN Especialidades E ON C.EspecialidadId = E.EspecialidadId
            GROUP BY E.NombreEspecialidad
            HAVING COUNT(C.CitaId) > 0
            ORDER BY Total DESC;
        """;

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String especialidad = rs.getString("NombreEspecialidad");
                double total = rs.getDouble("Total");
                Color color = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
                listaDatos.add(new ModelarGraficaCircular(color, especialidad, total));
            }

        } catch (SQLException e) {
            System.out.println("Error SQL al obtener datos para gráfico circular: " + e.getMessage());
        }
        return listaDatos;
    }

    // Obtener citas de un paciente específico
    public List<String> obtenerCitasPorPaciente(int pacienteId) throws SQLException {
        List<String> citas = new ArrayList<>();
        String sql = "SELECT CitaId, FechaCita, Estado FROM Citas WHERE PacienteId = ? ORDER BY FechaCita DESC";

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pacienteId);
            try (ResultSet rs = ps.executeQuery()) {
                SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm");
                while (rs.next()) {
                    int id = rs.getInt("CitaId");
                    Timestamp fecha = rs.getTimestamp("FechaCita");
                    String estado = rs.getString("Estado");
                    citas.add(id + " - " + formato.format(fecha) + " - " + estado);
                }
            }
        }
        return citas;
    }

    // Obtener datos de una cita específica
    public CitaMedica obtenerDatosCita(int citaId) throws SQLException {
        CitaMedica cita = null;
        String sql = "SELECT Estado, Motivo FROM Citas WHERE CitaId = ?";

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, citaId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    cita = new CitaMedica();
                    cita.setEstado(rs.getString("Estado"));
                    cita.setMotivo(rs.getString("Motivo"));
                }
            }
        }
        return cita;
    }

    // Filtro de citas por nombre de paciente
    public List<String[]> obtenerCitas(String filtroPaciente) {
        List<String[]> citas = new ArrayList<>();
        //Query para obtener citas
        String sql = "SELECT " +
                "c.CitaId, " +
                "CONCAT(p.pacienteId, ' - ', p.Nombre, ' ', p.Apellido) AS Paciente, " +
                "CONCAT(c.EspecialidadId, ' - ', e.NombreEspecialidad) AS Especialidad, " +
                "CONCAT(m.medicoId,' - ', m.Nombre, ' ', m.Apellido) AS Medico, " +
                "CONCAT(s.SalaId, ' - ', s.NombreSala) AS Sala, " +
                "c.FechaCita, c.Estado, c.Motivo " +
                "FROM Citas c " +
                "LEFT JOIN Pacientes p ON c.PacienteId = p.PacienteId " +
                "LEFT JOIN Especialidades e ON c.EspecialidadId = e.EspecialidadId " +
                "LEFT JOIN Medicos m ON c.MedicoId = m.MedicoId " +
                "LEFT JOIN Salas s ON c.SalaId = s.SalaId ";

        if (filtroPaciente != null && !filtroPaciente.isEmpty()) {
            sql += "WHERE CONCAT(p.Nombre, ' ', p.Apellido) LIKE ? ";
        }

        sql += "ORDER BY c.CitaId DESC;";

        try (Connection conn = conexion.establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (filtroPaciente != null && !filtroPaciente.isEmpty()) {
                ps.setString(1, "%" + filtroPaciente + "%");
            }
            // Llenado de la lista de Strings para la JTable.
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    // Convertimos los datos de BD a un array de Strings para la tabla visual.
                    String[] fila = new String[]{
                            String.valueOf(rs.getInt("CitaId")),
                            rs.getString("Paciente"),
                            rs.getString("Especialidad"),
                            rs.getString("Medico"),
                            rs.getString("Sala"),
                            rs.getDate("FechaCita").toString(),
                            rs.getString("Estado"),
                            rs.getString("Motivo")
                    };
                    citas.add(fila);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return citas;
    }
}
