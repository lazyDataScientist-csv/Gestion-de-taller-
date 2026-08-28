package com.taller.repositorio;

import com.taller.modelo.UsoRepuesto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsoRepuestoRepository extends JpaRepository<UsoRepuesto, Integer> {
}