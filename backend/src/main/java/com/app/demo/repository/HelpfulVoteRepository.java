package com.app.demo.repository;

import com.app.demo.model.HelpfulVote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HelpfulVoteRepository extends JpaRepository<HelpfulVote, Long> {

    // Verificar si un usuario ya votó en una reseña (evitar votos duplicados)
    boolean existsByReviewIdAndUserId(Long reviewId, Long userId);

    // Contar votos útiles de una reseña
    long countByReviewIdAndIsHelpfulTrue(Long reviewId);
}
