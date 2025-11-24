package com.mycompany.proyectofinal.Modelo;

// Esta clase representa a un paciente en nuestro sistema de clínica
// Es un POJO (Plain Old Java Object) con atributos, constructores, getters y setters
public class Paciente {

    // Atributos privados para seguir encapsulamiento
    private int idPaciente;   // ID único del paciente en la base de datos
    private String nombre;    // Nombre del paciente
    private String apellido;  // Apellido del paciente
    private String dni;       // Documento de identidad
    private int edad;         // Edad del paciente
    private String genero;    // Género (masculino, femenino, otro)
    private String telefono;  // Número de contacto
    private String correo;    // Correo electrónico

    // Constructor vacío (requerido para frameworks, serialización o uso de subclases)
    public Paciente() {}

    // Constructor completo para inicializar todos los atributos de una vez
    public Paciente(int idPaciente, String nombre, String apellido, String dni, int edad, String genero, String telefono, String correo) {
        this.idPaciente = idPaciente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.edad = edad;
        this.genero = genero;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Getters y setters para cada atributo (permite acceso controlado a los datos)
    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // Método toString sobrescrito para mostrar paciente de forma amigable
    // Útil para depuración, logs o interfaces que muestran pacientes
    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + dni + ")";
    }
}
