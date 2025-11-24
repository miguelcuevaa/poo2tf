
package com.mycompany.proyectofinal.Modelo;

import com.mycompany.proyectofinal.Modelo.Cita;
import java.util.Date;
import java.util.List;

public interface CitaRepository {
    List<Cita> buscarDisponibles(Date fecha, String especialidad, String rangoHora); // RangoHora e.g. "08:00-12:00"
    
    // Para Obj1: Registrar cita y cambiar a "Reservado", bloqueando horario
    void registrar(Cita cita);
    
    // Para Obj2: Actualizar cita (e.g., cambiar estado, sincronizar prescripciones/procedimientos/historiales)
    void actualizar(Cita cita);
    
    // Para Obj2: Cancelar cita (marcar como "Cancelada", liberar recursos)
    void cancelar(int citaId);
    
    // Método general: Listar todas las citas (para ver cambios)
    List<Cita> listarTodas();

    List<Cita> obtenerCitas(String filtroPaciente);
}
