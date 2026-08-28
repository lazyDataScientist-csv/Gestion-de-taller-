package com.taller.servicio;

import com.taller.modelo.Pago;
import com.taller.repositorio.PagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    public List<Pago> listarTodos() {
        return pagoRepository.findAll();
    }

    public void guardar(Pago pago) {
        if (pago.getPagoId() == null) {
            // Genera la fecha actual automáticamente
            pago.setFechaPago(LocalDateTime.now());
            
            // Asigna PENDIENTE si viene vacío
            if (pago.getEstado() == null || pago.getEstado().isEmpty()) {
                pago.setEstado("PENDIENTE");
            }
        }
        pagoRepository.save(pago);
    }

    public Pago obtenerPorId(Integer id) {
        return pagoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        pagoRepository.deleteById(id);
    }
}