package com.taller.servicio;

import com.taller.modelo.Mantenimiento;
import com.taller.repositorio.MantenimientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MantenimientoService {

    @Autowired
    private MantenimientoRepository mantenimientoRepository;

    public List<Mantenimiento> listarTodos() {
        return mantenimientoRepository.findAll();
    }

    public void guardar(Mantenimiento mantenimiento) {
        if (mantenimiento.getMantenimientoId() == null) {
            // Si es nuevo, asignamos la fecha y hora de inicio actual
            mantenimiento.setFechaInicio(LocalDateTime.now());
            // Por defecto, un mantenimiento nuevo empieza como PENDIENTE
            if (mantenimiento.getEstado() == null || mantenimiento.getEstado().isEmpty()) {
                mantenimiento.setEstado("PENDIENTE");
            }
        }
        mantenimientoRepository.save(mantenimiento);
    }

    public Mantenimiento obtenerPorId(Integer id) {
        return mantenimientoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        mantenimientoRepository.deleteById(id);
    }
}