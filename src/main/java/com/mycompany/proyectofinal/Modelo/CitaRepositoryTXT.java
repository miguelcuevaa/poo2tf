package com.mycompany.proyectofinal.Modelo;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Yo implemento ICitaRepository, así que esta clase será responsable de guardar, obtener y exportar citas.
// Estoy usando un ArrayList interno como "base de datos en memoria", muy útil para pruebas rápidas o
// simulaciones sin conectarme a SQL.
public class CitaRepositoryTXT implements ICitaRepository {

    // Este es mi almacenamiento en memoria para las citas.
    // Lo inicializo vacío y lo uso para agregar y listar citas.
    private final List<Cita> citas = new ArrayList<>();

    // Este método guarda una cita en la lista interna.
    // Devuelve true si se agrega correctamente.
    @Override
    public boolean guardar(Cita cita) {
        return citas.add(cita);
    }

    // Devuelve todas las citas guardadas.
    // Uso "new ArrayList<>(citas)" para que no se pueda modificar directamente mi lista interna desde fuera.
    @Override
    public List<Cita> obtenerTodas() {
        return new ArrayList<>(citas);
    }

    // Este método NO está en la interfaz, es opcional.
    // Permite eliminar una cita usando su ID.
    // Uso removeIf con expresión lambda para filtrar por citaId.
    public boolean eliminar(int idCita) {
        return citas.removeIf(c -> c.getCitaId() == idCita);
    }

    // Este método exporta todas las citas a un archivo TXT.
    // Primero reviso si hay citas; si no hay, retorno false y muestro un mensaje.
    @Override
    public boolean exportarCitasATxt(String nombreArchivo) {
        if (citas.isEmpty()) {
            System.out.println("No hay citas para exportar.");
            return false;
        }

        // Uso try-with-resources para asegurarme de cerrar el BufferedWriter automáticamente.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
            writer.write("=== REPORTE DE CITAS ===\n\n");

            // Itero cada cita de mi lista
            for (Cita c : citas) {
                // Escribo todos los campos de la cita. Uso safeString para evitar nulls.
                writer.write("ID Cita: " + c.getCitaId() + "\n");
                writer.write("Especialidad: " + safeString(c.getNombreEspecialidad()) + "\n");
                writer.write("Paciente: " + safeString(c.getNombrePaciente()) + "\n");
                writer.write("Medico ID: " + c.getMedicoId() + "\n");
                writer.write("Sala ID: " + c.getSalaId() + "\n");
                // Para la fecha, reviso si no es null; si es null, pongo "N/A"
                writer.write("Fecha: " + (c.getFechaCita() != null ? c.getFechaCita() : "N/A") + "\n");
                writer.write("Estado: " + safeString(c.getEstado()) + "\n");
                writer.write("Motivo: " + safeString(c.getMotivo()) + "\n");
                writer.write("-----------------------------\n");
            }

            // Flush asegura que todo se escriba en el archivo
            writer.flush();
            System.out.println("Archivo generado correctamente: " + nombreArchivo);
            return true;

        } catch (IOException e) {
            // Si ocurre algún error, muestro el mensaje y retorno false
            System.out.println("Error al generar archivo: " + e.getMessage());
            return false;
        }
    }

    // Este método lo uso para no tener NullPointerException al imprimir Strings
    // Si el String es null, devuelvo vacío.
    private String safeString(String s) {
        return s == null ? "" : s;
    }
}
