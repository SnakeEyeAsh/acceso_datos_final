package com.app.demo.service;

import com.app.demo.model.Company;
import com.app.demo.model.Review;
import com.app.demo.model.User;
import com.app.demo.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserService userService;
    private final CompanyService companyService;

    public ReviewService(ReviewRepository reviewRepository, UserService userService, CompanyService companyService) {
        this.reviewRepository = reviewRepository;
        this.userService = userService;
        this.companyService = companyService;
    }

    // Crear reseña y recalcular promedio de la empresa
    public Review create(Long userId, Long companyId, Review review) {
        User user = userService.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Company company = companyService.findById(companyId);

        review.setUser(user);
        review.setCompany(company);

        Review saved = reviewRepository.save(review);

        // Recalcular avg_rating de la empresa
        recalculateCompanyRating(companyId);

        return saved;
    }

    // Obtener reseñas de una empresa
    public List<Review> findByCompany(Long companyId) {
        return reviewRepository.findByCompanyId(companyId);
    }

    // Obtener reseñas de un usuario
    public List<Review> findByUser(Long userId) {
        return reviewRepository.findByUserId(userId);
    }

    // Recalcular el promedio de rating de una empresa
    private void recalculateCompanyRating(Long companyId) {
        List<Review> reviews = reviewRepository.findByCompanyId(companyId);
        double avg = reviews.stream()
                .mapToInt(Review::getRatingGeneral)
                .average()
                .orElse(0.0);
        companyService.updateAvgRating(companyId, avg);
    }
}
