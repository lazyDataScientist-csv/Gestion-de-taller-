package com.taller.servicio;

import com.taller.modelo.Factura;
import com.taller.repositorio.FacturaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FacturaService {

    @Autowired
    private FacturaRepository facturaRepository;

    public List<Factura> listarTodos() {
        return facturaRepository.findAll();
    }

    public void guardar(Factura factura) {
        // Genera la fecha automáticamente si es una factura nueva
        if (factura.getFacturaId() == null) {
            factura.setFecha(LocalDateTime.now());
        }

        // Escudo anti-negativos para el Total
        if (factura.getTotal() != null && factura.getTotal().compareTo(BigDecimal.ZERO) < 0) {
            factura.setTotal(BigDecimal.ZERO);
        }

        facturaRepository.save(factura);
    }

    public Factura obtenerPorId(Integer id) {
        return facturaRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        facturaRepository.deleteById(id);
    }
}