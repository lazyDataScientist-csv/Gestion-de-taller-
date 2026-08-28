package com.taller.servicio;

import com.taller.modelo.Mecanico;
import com.taller.repositorio.MecanicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MecanicoService {

    @Autowired
    private MecanicoRepository mecanicoRepository;

    public List<Mecanico> listarTodos() {
        return mecanicoRepository.findAll();
    }

    public void guardar(Mecanico mecanico) {
        mecanicoRepository.save(mecanico);
    }

    public Mecanico obtenerPorId(Integer id) {
        return mecanicoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        mecanicoRepository.deleteById(id);
    }
}