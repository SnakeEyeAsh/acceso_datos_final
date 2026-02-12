package com.app.demo.controller;

import com.app.demo.dto.VoteRequest;
import com.app.demo.model.HelpfulVote;
import com.app.demo.service.HelpfulVoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/votes")
public class HelpfulVoteController {

    private final HelpfulVoteService helpfulVoteService;

    public HelpfulVoteController(HelpfulVoteService helpfulVoteService) {
        this.helpfulVoteService = helpfulVoteService;
    }

    // POST /api/votes/review/123 — votar en una reseña
    @PostMapping("/review/{reviewId}")
    public ResponseEntity<HelpfulVote> vote(@PathVariable Long reviewId, @RequestBody VoteRequest request) {
        return ResponseEntity.ok(helpfulVoteService.vote(reviewId, request.getUserId(), request.getIsHelpful()));
    }

    // GET /api/votes/review/123/count — contar votos útiles
    @GetMapping("/review/{reviewId}/count")
    public ResponseEntity<Long> countHelpful(@PathVariable Long reviewId) {
        return ResponseEntity.ok(helpfulVoteService.countHelpful(reviewId));
    }
}
