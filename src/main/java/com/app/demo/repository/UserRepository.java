package com.app.demo.repository;

import com.app.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Para login: buscar usuario por email
    Optional<User> findByEmail(String email);

    // Para validar registro: verificar si ya existe el email o username
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
