package com.mycompany.proyectofinal.Modelo;

import java.util.Date;

/**
 * Clase abstracta Cita que representa la estructura general de cualquier cita médica.
 * Es abstracta porque no quiero instancias directas de Cita, sino que otras clases la extiendan
 * y definan la lógica concreta de disponibilidad mediante el método abstracto validarDisponibilidad().
 */
public abstract class Cita {

    // Atributos protegidos para que las subclases tengan acceso directo
    protected int citaId;                 // ID único de la cita
    protected int pacienteId;             // ID del paciente
    protected String nombrePaciente;      // Nombre completo del paciente
    protected String numeroDocumento;     // Documento de identidad del paciente
    protected String numeroPoliza;        // Número de póliza si aplica
    protected int medicoId;               // ID del médico asignado
    protected String nombreMedico;        // Nombre completo del médico
    protected String nombreEspecialidad;  // Nombre de la especialidad médica
    protected int salaId;                 // ID de la sala asignada
    protected String nombreSala;          // Nombre de la sala
    protected String nombreDepartamento;  // Nombre del departamento o área
    protected Date fechaCita;             // Fecha y hora de la cita
    protected String estado;              // Estado de la cita (Reservada, Cancelada, etc.)
    protected String motivo;              // Motivo de cancelación o notas adicionales

    /**
     * Constructor vacío necesario para instancias de subclases o clases anónimas.
     */
    protected Cita() {}

    /**
     * Constructor completo que inicializa todos los atributos de la cita.
     * Útil para crear objetos con toda la información ya cargada.
     */
    public Cita(int citaId, int pacienteId, String nombrePaciente, String numeroDocumento, String numeroPoliza,
                int medicoId, String nombreMedico, String nombreEspecialidad, int salaId,
                String nombreSala, String nombreDepartamento, Date fechaCita, String estado, String motivo) {

        this.citaId = citaId;
        this.pacienteId = pacienteId;
        this.nombrePaciente = nombrePaciente;
        this.numeroDocumento = numeroDocumento;
        this.numeroPoliza = numeroPoliza;
        this.medicoId = medicoId;
        this.nombreMedico = nombreMedico;
        this.nombreEspecialidad = nombreEspecialidad;
        this.salaId = salaId;
        this.nombreSala = nombreSala;
        this.nombreDepartamento = nombreDepartamento;
        this.fechaCita = fechaCita;
        this.estado = estado;
        this.motivo = motivo;
    }

    /*
      Método abstracto que obliga a las subclases a definir cómo validar si la cita
      está disponible en el sistema.
      retorna true si la cita está disponible, false en caso contrario
     */
    public abstract boolean validarDisponibilidad();

    // Getters y Setters para encapsular los datos
    public int getCitaId() { return citaId; }
    public void setCitaId(int citaId) { this.citaId = citaId; }

    public int getPacienteId() { return pacienteId; }
    public void setPacienteId(int pacienteId) { this.pacienteId = pacienteId; }

    public String getNombrePaciente() { return nombrePaciente; }
    public void setNombrePaciente(String nombrePaciente) { this.nombrePaciente = nombrePaciente; }

    public String getNumeroDocumento() { return numeroDocumento; }
    public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }

    public String getNumeroPoliza() { return numeroPoliza; }
    public void setNumeroPoliza(String numeroPoliza) { this.numeroPoliza = numeroPoliza; }

    public int getMedicoId() { return medicoId; }
    public void setMedicoId(int medicoId) { this.medicoId = medicoId; }

    public String getNombreMedico() { return nombreMedico; }
    public void setNombreMedico(String nombreMedico) { this.nombreMedico = nombreMedico; }

    public String getNombreEspecialidad() { return nombreEspecialidad; }
    public void setNombreEspecialidad(String nombreEspecialidad) { this.nombreEspecialidad = nombreEspecialidad; }

    public int getSalaId() { return salaId; }
    public void setSalaId(int salaId) { this.salaId = salaId; }

    public String getNombreSala() { return nombreSala; }
    public void setNombreSala(String nombreSala) { this.nombreSala = nombreSala; }

    public String getNombreDepartamento() { return nombreDepartamento; }
    public void setNombreDepartamento(String nombreDepartamento) { this.nombreDepartamento = nombreDepartamento; }

    public Date getFechaCita() { return fechaCita; }
    public void setFechaCita(Date fechaCita) { this.fechaCita = fechaCita; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    /*
      Método para mostrar información resumida de la cita.
     */
    @Override
    public String toString() {
        return citaId + " - " + nombreEspecialidad + " - " + nombreMedico + " - " + nombreSala + " - " + fechaCita + " - " + estado;
    }
}
