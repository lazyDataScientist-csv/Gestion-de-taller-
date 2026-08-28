package com.taller.config;

import com.taller.modelo.Rol;
import com.taller.modelo.Usuario;
import com.taller.repositorio.RolRepository;
import com.taller.repositorio.UsuarioRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            // 1. Verificamos si ya existe el rol ADMIN, si no, lo creamos
            Rol rolAdmin = rolRepository.findByNombre("ROLE_ADMIN");
            if (rolAdmin == null) {
                rolAdmin = new Rol();
                rolAdmin.setNombre("ROLE_ADMIN");
                rolRepository.save(rolAdmin);
            }

            // 2. Verificamos si ya existe el usuario admin, si no, lo creamos y encriptamos su clave
            if (usuarioRepository.findByUsername("admin") == null) {
                Usuario admin = new Usuario();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("12345")); // ¡Aquí ocurre la encriptación!
                admin.setRoles(List.of(rolAdmin));
                usuarioRepository.save(admin);
                System.out.println("====== USUARIO ADMIN CREADO EN LA BASE DE DATOS ======");
            }
        };
    }
}