package com.app.demo.controller;

import com.app.demo.dto.ReviewRequest;
import com.app.demo.model.Review;
import com.app.demo.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // POST /api/reviews — crear reseña
    @PostMapping
    public ResponseEntity<Review> create(@RequestBody ReviewRequest request) {
        Review review = new Review();
        review.setTitle(request.getTitle());
        review.setPros(request.getPros());
        review.setCons(request.getCons());
        review.setRatingGeneral(request.getRatingGeneral());
        review.setWorkLifeBalance(request.getWorkLifeBalance());
        review.setCultureRating(request.getCultureRating());
        review.setIsCurrentEmployee(request.getIsCurrentEmployee());
        return ResponseEntity.ok(reviewService.create(request.getUserId(), request.getCompanyId(), review));
    }

    // GET /api/reviews/company/123 — reseñas de una empresa
    @GetMapping("/company/{companyId}")
    public ResponseEntity<List<Review>> findByCompany(@PathVariable Long companyId) {
        return ResponseEntity.ok(reviewService.findByCompany(companyId));
    }

    // GET /api/reviews/user/123 — reseñas de un usuario
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Review>> findByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(reviewService.findByUser(userId));
    }
}
