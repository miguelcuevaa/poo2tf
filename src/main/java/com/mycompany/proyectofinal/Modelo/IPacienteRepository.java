package com.mycompany.proyectofinal.Modelo;

import java.sql.Date;
import java.util.List;

// Yo defino la interfaz que cualquier repositorio de pacientes debe implementar
// Esto me permite cambiar la implementación (Base de datos, TXT, JSON, etc.) sin afectar la lógica de la aplicación
public interface IPacienteRepository {

    // Este método registra un paciente en el repositorio
    // Recibe los datos del paciente y devuelve el ID generado en la base de datos
    int registrarPaciente(String nombre, String apellido, Date fechaNacimiento,
                          String genero, String correo, String telefono, String direccion);

    // Este método devuelve todos los pacientes en forma de lista de strings
    // Cada string tiene el formato "ID - Nombre Apellido"
    // Esto mantiene compatibilidad con la UI actual que solo muestra ID y nombre completo
    List<String> obtenerTodosPacientes();

    // Este método exporta los pacientes a un archivo TXT
    // Retorna la ruta del archivo generado, o null si hubo algún error
    // Sirve para crear respaldos o para integración con otras aplicaciones
    String exportarPacientesATXT();
}
