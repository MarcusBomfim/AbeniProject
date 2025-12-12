package com.example.AbeniProject.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AbeniProject.Models.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByUsername(String username);
}
