package com.mycompany.proyectofinal.Modelo;

import com.mycompany.proyectofinal.Modelo.Cita;
import java.util.List;

// Yo defino un contrato que cualquier repositorio de citas debe cumplir.
// Esto significa que cualquier clase que implemente ICitaRepository debe
// implementar estos métodos para manejar objetos Cita.
public interface ICitaRepository {

    // Guardar una cita en el repositorio (puede ser en memoria, en archivo, o en BD)
    // Devuelve true si la operación fue exitosa
    boolean guardar(Cita cita);

    // Obtener todas las citas que existen en el repositorio
    // Devuelve una lista de objetos Cita
    List<Cita> obtenerTodas();

    // Exportar las citas a un archivo de texto
    // Recibe la ruta/nombre del archivo
    // Devuelve true si se pudo generar correctamente
    boolean exportarCitasATxt(String ruta);
}
