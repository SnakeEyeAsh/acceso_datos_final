package com.app.demo.repository;

import com.app.demo.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Todas las reseñas de una empresa
    List<Review> findByCompanyId(Long companyId);

    // Todas las reseñas de un usuario
    List<Review> findByUserId(Long userId);
}
