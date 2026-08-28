package com.taller.servicio;

import com.taller.modelo.Vehiculo;
import com.taller.repositorio.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    public List<Vehiculo> listarTodos() {
        return vehiculoRepository.findAll();
    }

    // Método para guardar con validación de fecha
    public void guardar(Vehiculo vehiculo) {
        if (vehiculo.getVehiculoId() == null) {
            // Si el ID es nulo, es un vehículo nuevo. Le inyectamos la fecha y hora actual.
            vehiculo.setFechaRegistro(java.time.LocalDateTime.now());
        } else {
            // Si ya tiene ID, es una edición. Buscamos su fecha original para no sobrescribirla con nulo.
            Vehiculo vehiculoExistente = vehiculoRepository.findById(vehiculo.getVehiculoId()).orElse(null);
            if (vehiculoExistente != null) {
                vehiculo.setFechaRegistro(vehiculoExistente.getFechaRegistro());
            }
        }
        
        // Ahora sí, lo guardamos con todos sus datos completos
        vehiculoRepository.save(vehiculo);
    }

    public Vehiculo obtenerPorId(Integer id) {
        return vehiculoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        vehiculoRepository.deleteById(id);
    }
}