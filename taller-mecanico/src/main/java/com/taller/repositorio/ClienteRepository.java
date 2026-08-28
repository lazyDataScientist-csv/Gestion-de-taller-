package com.taller.repositorio;

import com.taller.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    // ¡Con solo esto, Spring ya sabe cómo hacer el CRUD completo de la tabla cliente!
}