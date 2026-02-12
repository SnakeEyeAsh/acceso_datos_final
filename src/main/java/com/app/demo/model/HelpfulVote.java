package com.app.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "helpful_votes")
public class HelpfulVote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Muchos votos pertenecen a una reseña
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "review_id")
    private Review review;

    // Muchos votos pertenecen a un usuario
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "is_helpful")
    private Boolean isHelpful;

    public HelpfulVote() {
    }

    public HelpfulVote(Review review, User user, Boolean isHelpful) {
        this.review = review;
        this.user = user;
        this.isHelpful = isHelpful;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Review getReview() {
        return review;
    }

    public void setReview(Review review) {
        this.review = review;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Boolean getIsHelpful() {
        return isHelpful;
    }

    public void setIsHelpful(Boolean isHelpful) {
        this.isHelpful = isHelpful;
    }
}
