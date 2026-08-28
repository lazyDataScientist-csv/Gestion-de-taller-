package com.taller.servicio;

import com.taller.modelo.Repuesto;
import com.taller.repositorio.RepuestoRepository;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RepuestoService {

    @Autowired
    private RepuestoRepository repuestoRepository;

    public List<Repuesto> listarTodos() {
        return repuestoRepository.findAll();
    }

    @Transactional
    public void guardar(Repuesto repuesto) {
        if (repuesto.getStock() < 0) {
            repuesto.setStock(0);
        }
        
        // Forma correcta de comparar y asignar un BigDecimal en Java
        if (repuesto.getPrecioUnit() != null && repuesto.getPrecioUnit().compareTo(BigDecimal.ZERO) < 0) {
            repuesto.setPrecioUnit(BigDecimal.ZERO);
        }
        
        repuestoRepository.save(repuesto);
    }

    public Repuesto obtenerPorId(Integer id) {
        return repuestoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repuestoRepository.deleteById(id);
    }
}