package com.taller.repositorio;

import com.taller.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // Método clave para que Spring Security busque al usuario en la BD
    Usuario findByUsername(String username);
}