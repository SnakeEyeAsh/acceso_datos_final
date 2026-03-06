package com.app.demo.service;

import com.app.demo.model.HelpfulVote;
import com.app.demo.model.Review;
import com.app.demo.model.User;
import com.app.demo.repository.HelpfulVoteRepository;
import com.app.demo.repository.ReviewRepository;
import org.springframework.stereotype.Service;

@Service
public class HelpfulVoteService {

    private final HelpfulVoteRepository helpfulVoteRepository;
    private final ReviewRepository reviewRepository;
    private final UserService userService;

    public HelpfulVoteService(HelpfulVoteRepository helpfulVoteRepository, ReviewRepository reviewRepository, UserService userService) {
        this.helpfulVoteRepository = helpfulVoteRepository;
        this.reviewRepository = reviewRepository;
        this.userService = userService;
    }

    // Votar si una reseña es útil o no
    public HelpfulVote vote(Long reviewId, Long userId, boolean isHelpful) {
        // Verificar que no haya votado ya
        if (helpfulVoteRepository.existsByReviewIdAndUserId(reviewId, userId)) {
            throw new RuntimeException("Ya votaste en esta reseña");
        }

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Reseña no encontrada"));
        User user = userService.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        HelpfulVote vote = new HelpfulVote(review, user, isHelpful);
        return helpfulVoteRepository.save(vote);
    }

    // Contar votos útiles de una reseña
    public long countHelpful(Long reviewId) {
        return helpfulVoteRepository.countByReviewIdAndIsHelpfulTrue(reviewId);
    }
}
