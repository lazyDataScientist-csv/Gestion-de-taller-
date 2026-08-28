package com.taller.servicio;

import com.taller.modelo.Cliente;
import com.taller.repositorio.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // Método para obtener todos los clientes y mandarlos a la pantalla
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }
    
    // Método para guardar un cliente nuevo (o actualizar uno existente)
    public void guardar(Cliente cliente) {
        clienteRepository.save(cliente);
    }
    
    // Busca un cliente por su ID para poder editarlo
    public Cliente obtenerPorId(Integer id) {
        return clienteRepository.findById(id).orElse(null);
    }

    // Borra al cliente definitivamente
    public void eliminar(Integer id) {
        clienteRepository.deleteById(id);
    }
}