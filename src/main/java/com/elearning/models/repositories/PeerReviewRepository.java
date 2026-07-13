package com.elearning.models.repositories;

import com.elearning.models.entities.PeerReview;
import com.elearning.models.entities.Submission;
import com.elearning.models.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PeerReviewRepository extends JpaRepository<PeerReview, Long> {
    List<PeerReview> findByReviewer(User reviewer);
    List<PeerReview> findByReviewerAndStatus(User reviewer, String status);
    List<PeerReview> findBySubmission(Submission submission);
    Optional<PeerReview> findBySubmissionAndReviewer(Submission submission, User reviewer);
}
