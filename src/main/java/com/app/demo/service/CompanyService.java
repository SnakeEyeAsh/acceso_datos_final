package com.app.demo.service;

import com.app.demo.model.Company;
import com.app.demo.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    // Crear empresa (si no existe una con el mismo nombre)
    public Company create(Company company) {
        if (companyRepository.existsByNameIgnoreCase(company.getName())) {
            throw new RuntimeException("Ya existe una empresa con ese nombre");
        }
        company.setAvgRating(0.0);
        return companyRepository.save(company);
    }

    // Listar todas las empresas
    public List<Company> findAll() {
        return companyRepository.findAll();
    }

    // Buscar empresa por ID
    public Company findById(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empresa no encontrada"));
    }

    // Buscar empresas por nombre
    public List<Company> searchByName(String name) {
        return companyRepository.findByNameContainingIgnoreCase(name);
    }

    // Actualizar el promedio de rating
    public void updateAvgRating(Long companyId, Double newAvg) {
        Company company = findById(companyId);
        company.setAvgRating(newAvg);
        companyRepository.save(company);
    }
}
