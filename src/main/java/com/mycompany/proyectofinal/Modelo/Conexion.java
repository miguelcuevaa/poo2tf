package com.mycompany.proyectofinal.Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

// Yo manejo la conexión con la base de datos SQL Server
// y me aseguro de que otras clases puedan obtener un Connection válido.
public class Conexion {

    // Este objeto Connection es el que devolveré para hacer consultas o inserciones
    Connection conectar = null;

    // Datos necesarios para conectarme a la base de datos
    String usuario = "root";       // Usuario de SQL Server
    String contrasenia = "root2";  // Contraseña del usuario
    String bd = "ClinicaRicardoPalma"; // Nombre de la base de datos
    String ip = "localhost";       // Dirección del servidor
    String puerto = "1433";        // Puerto por defecto de SQL Server

    // Este método establece la conexión con la base de datos y me devuelve un objeto Connection
    public Connection establecerConexion() {
        try {
            // Cargo el driver de SQL Server para poder usar JDBC
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            // Construyo la cadena de conexión usando los datos de arriba
            String cadena = "jdbc:sqlserver://" + ip + ":" + puerto + ";" +
                            "databaseName=" + bd + ";" +
                            "encrypt=true;trustServerCertificate=true";

            // Intento conectarme a la base de datos
            conectar = DriverManager.getConnection(cadena, usuario, contrasenia);

            // Esto es opcional: mostrar un mensaje de éxito
            // JOptionPane.showMessageDialog(null, "Conexión correcta a la base de datos");

        } catch (Exception e) {
            // Si algo falla, aviso al usuario y muestro la traza de error
            JOptionPane.showMessageDialog(null, "Error en la conexion con la base de datos");
            e.printStackTrace();
        }

        // Devuelvo el objeto Connection (puede ser null si hubo error)
        return conectar;
    }
}
