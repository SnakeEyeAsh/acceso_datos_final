package com.app.demo.controller;

import com.app.demo.model.Company;
import com.app.demo.service.CompanyService;
import jakarta.persistence.EntityManager;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    private final CompanyService companyService;
    private final EntityManager entityManager;

    public CompanyController(CompanyService companyService, EntityManager entityManager) {
        this.companyService = companyService;
        this.entityManager = entityManager;
    }

    // GET /api/companies/debug — diagnostico con SQL nativo
    @GetMapping("/debug")
    public ResponseEntity<?> debug() {
        List<?> rows = entityManager.createNativeQuery("SELECT id, name FROM public.companies").getResultList();
        return ResponseEntity.ok(rows);
    }

    // POST /api/companies — crear empresa nueva
    @PostMapping
    public ResponseEntity<Company> create(@RequestBody Company company) {
        return ResponseEntity.ok(companyService.create(company));
    }

    // GET /api/companies — listar todas
    @GetMapping
    public ResponseEntity<List<Company>> findAll() {
        return ResponseEntity.ok(companyService.findAll());
    }

    // GET /api/companies/123 — buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Company> findById(@PathVariable Long id) {
        return ResponseEntity.ok(companyService.findById(id));
    }

    // GET /api/companies/search?name=google — buscar por nombre
    @GetMapping("/search")
    public ResponseEntity<List<Company>> search(@RequestParam String name) {
        return ResponseEntity.ok(companyService.searchByName(name));
    }
}
