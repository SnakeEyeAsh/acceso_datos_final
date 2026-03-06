package com.app.demo.repository;

import com.app.demo.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    // Buscar empresas por nombre (parcial, sin importar mayúsculas)
    List<Company> findByNameContainingIgnoreCase(String name);

    // Verificar si ya existe una empresa con ese nombre
    boolean existsByNameIgnoreCase(String name);
}
