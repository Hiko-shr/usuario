package com.spaces.spaces.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.spaces.spaces.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}