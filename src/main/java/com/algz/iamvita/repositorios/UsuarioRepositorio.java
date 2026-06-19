package com.algz.iamvita.repositorios;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.algz.iamvita.entidades.Usuario;

@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, UUID>{

    Optional<Usuario> findByEmail(String email);
    
    boolean existsByEmail(String email);
}
