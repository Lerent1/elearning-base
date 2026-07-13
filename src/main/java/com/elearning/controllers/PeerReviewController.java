package com.elearning.controllers;

import com.elearning.models.entities.Submission;
import com.elearning.models.services.PeerReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PeerReviewController {

    private final PeerReviewService peerReviewService;

    @PostMapping("/assignments/{assignmentId}/submit")
    public ResponseEntity<Submission> submitAssignment(
            @PathVariable Long assignmentId,
            @RequestBody SubmitRequest request
    ) {
        Submission submission = peerReviewService.submitAssignment(
                assignmentId,
                request.getContent()
        );

        return ResponseEntity.ok(submission);
    }

    @PostMapping("/reviews/{reviewId}/grade")
    public ResponseEntity<String> gradePeerReview(
            @PathVariable Long reviewId,
            @RequestBody GradeRequest request
    ) {
        peerReviewService.gradePeerReview(
                reviewId,
                request.getScore()
        );

        return ResponseEntity.ok("Grade submitted successfully");
    }

    @GetMapping("/submissions/{submissionId}")
    public ResponseEntity<Submission> getSubmission(
            @PathVariable Long submissionId
    ) {
        return ResponseEntity.ok(
                peerReviewService.getSubmission(submissionId)
        );
    }

    public static class SubmitRequest {
        private String content;

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }

    public static class GradeRequest {
        private Double score;

        public Double getScore() {
            return score;
        }

        public void setScore(Double score) {
            this.score = score;
        }
    }
}
