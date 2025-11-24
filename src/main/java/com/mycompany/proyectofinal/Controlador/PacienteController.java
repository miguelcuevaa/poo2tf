/*
Esta clase PacienteController actúa como intermediaria entre la vista y la base de datos.
Su función principal es manejar la lógica de pacientes, como registrar un nuevo paciente.
Separa la lógica de acceso a datos (Repositorio) de la lógica de la interfaz de usuario.
*/

package com.mycompany.proyectofinal.Controlador;

// Importo el repositorio para poder realizar operaciones SQL sobre pacientes
import com.mycompany.proyectofinal.Modelo.PacienteSQLServerRepository;

// Importo java.sql.Date para manejar fechas de nacimiento
import java.sql.Date;

// Declaración de la clase PacienteController
// Esta clase centraliza la lógica relacionada con los pacientes
public class PacienteController {

    // Creamos una instancia del repositorio de pacientes
    // Esto nos permite interactuar con la base de datos
    private final PacienteSQLServerRepository pacienteRepo;

    // Constructor de la clase
    // Inicializa el repositorio de pacientes
    public PacienteController() {
        pacienteRepo = new PacienteSQLServerRepository();
    }

    // Método para registrar un nuevo paciente
    // Recibe todos los datos necesarios y los pasa al repositorio
    // Devuelve un int que indica si la operación fue exitosa (por ejemplo, el ID generado)
    public int registrarPaciente(String nombre, String apellido, Date fechaNac, String genero,
                                 String correo, String telefono, String direccion) {
        return pacienteRepo.registrarPaciente(nombre, apellido, fechaNac, genero, correo, telefono, direccion);
    }
}
