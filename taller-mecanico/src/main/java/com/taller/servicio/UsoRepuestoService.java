package com.taller.servicio;

import com.taller.modelo.UsoRepuesto;
import com.taller.modelo.Repuesto;
import com.taller.repositorio.UsoRepuestoRepository;
import com.taller.repositorio.RepuestoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Importante
import java.util.List;

@Service
public class UsoRepuestoService {

    @Autowired
    private UsoRepuestoRepository usoRepuestoRepository;

    @Autowired
    private RepuestoRepository repuestoRepository;

    public List<UsoRepuesto> listarTodos() {
        return usoRepuestoRepository.findAll();
    }

    @Transactional // Esto asegura que ambas tablas se actualicen juntas o ninguna
    public void guardar(UsoRepuesto usoRepuesto) {
        // 1. Buscamos el repuesto real en la base de datos para ver cuánto stock tiene
        Repuesto repuesto = repuestoRepository.findById(usoRepuesto.getRepuesto().getRepuestoId()).orElse(null);

        if (repuesto != null) {
            // 2. Calculamos el nuevo stock
            int stockActual = repuesto.getStock();
            int cantidadUsada = usoRepuesto.getCantidad();
            
            if (stockActual >= cantidadUsada) {
                repuesto.setStock(stockActual - cantidadUsada);
                
                // 3. Guardamos el repuesto actualizado
                repuestoRepository.save(repuesto);
                
                // 4. Guardamos el registro de uso
                usoRepuestoRepository.save(usoRepuesto);
            } else {
                // Aquí podrías lanzar una excepción si no hay suficiente stock
                throw new RuntimeException("No hay suficiente stock para el repuesto: " + repuesto.getNombre());
            }
        }
    }

    public UsoRepuesto obtenerPorId(Integer id) {
        return usoRepuestoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        usoRepuestoRepository.deleteById(id);
    }
}