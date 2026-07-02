package com.speedracer_backend.repository;

import com.speedracer_backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<Usuario> findByNomeIgnoreCase(String nome);

    boolean existsByNomeIgnoreCase(String nome);

}