package com.taller.servicio;

import com.taller.modelo.Asignacion;
import com.taller.repositorio.AsignacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AsignacionService {

    @Autowired
    private AsignacionRepository asignacionRepository;

    public List<Asignacion> listarTodos() {
        return asignacionRepository.findAll();
    }

    public void guardar(Asignacion asignacion) {
        if (asignacion.getAsignacionId() == null) {
            // Fecha automática
            asignacion.setFechaAsignacion(LocalDateTime.now());
            
            // Valores por defecto si vienen vacíos
            if (asignacion.getPrioridad() == null || asignacion.getPrioridad().isEmpty()) {
                asignacion.setPrioridad("NORMAL");
            }
            if (asignacion.getEstado() == null || asignacion.getEstado().isEmpty()) {
                asignacion.setEstado("PENDIENTE");
            }
        }
        asignacionRepository.save(asignacion);
    }

    public Asignacion obtenerPorId(Integer id) {
        return asignacionRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        asignacionRepository.deleteById(id);
    }
}