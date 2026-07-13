package com.elearning.models.services;

import com.elearning.exceptions.BusinessException;
import com.elearning.models.entities.*;
import com.elearning.models.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PeerReviewService {
    private final AssignmentRepository assignmentRepository;
    private final SubmissionRepository submissionRepository;
    private final PeerReviewRepository peerReviewRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;

    public User getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException(401, "Unauthorized"));
    }

    public Submission submitAssignment(Long assignmentId,
                                       String content) {

        User student = getCurrentUser();

        if (!"STUDENT".equals(student.getRole())) {
            throw new BusinessException(403, "Only students can submit assignments");
        }

        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new BusinessException(404, "Assignment not found"));

        if (assignment.getDueDate().isBefore(LocalDateTime.now())) {
            throw new BusinessException(400, "Deadline has passed");
        }

        enrollmentRepository.findByStudentAndCourse(student, assignment.getCourse())
                .orElseThrow(() -> new BusinessException(403, "Not enrolled"));

        submissionRepository.findByAssignmentAndStudent(assignment, student)
                .ifPresent(s -> {
                    throw new BusinessException(409, "Already submitted");
                });

        Submission submission = new Submission();
        submission.setAssignment(assignment);
        submission.setStudent(student);
        submission.setSubmissionFile(content);
        submission.setSubmittedAt(LocalDateTime.now());
        submission.setStatus("PENDING");

        submission = submissionRepository.save(submission);

        List<User> candidates = enrollmentRepository
                .findByCourseAndStatus(assignment.getCourse(), "ACTIVE")
                .stream()
                .map(Enrollment::getStudent)
                .filter(u -> "STUDENT".equals(u.getRole()))
                .filter(u -> !u.getId().equals(student.getId()))
                .toList();

        if (candidates.size() < 2) {
            throw new BusinessException(400, "Not enough students");
        }

        Collections.shuffle(candidates);

        User r1 = candidates.get(0);
        User r2 = candidates.get(1);

        if (r1.getId().equals(r2.getId())) {
            throw new BusinessException(500, "Duplicate reviewer");
        }

        PeerReview pr1 = new PeerReview();
        pr1.setSubmission(submission);
        pr1.setReviewer(r1);
        pr1.setStatus("ASSIGNED");
        pr1.setAssignedAt(LocalDateTime.now());

        PeerReview pr2 = new PeerReview();
        pr2.setSubmission(submission);
        pr2.setReviewer(r2);
        pr2.setStatus("ASSIGNED");
        pr2.setAssignedAt(LocalDateTime.now());

        peerReviewRepository.save(pr1);
        peerReviewRepository.save(pr2);

        submission.setStatus("ASSIGNED");
        return submissionRepository.save(submission);
    }

    public void gradePeerReview(Long reviewId,
                                Double score) {

        User reviewer = getCurrentUser();

        if (score == null || score < 0 || score > 100) {
            throw new BusinessException(400, "Invalid score");
        }

        PeerReview review = peerReviewRepository.findById(reviewId)
                .orElseThrow(() -> new BusinessException(404, "Review not found"));

        if (!review.getReviewer().getId().equals(reviewer.getId())) {
            throw new BusinessException(403, "Not your review");
        }

        if ("COMPLETED".equals(review.getStatus())) {
            throw new BusinessException(409, "Already graded");
        }

        review.setScore(score.intValue());
        review.setStatus("COMPLETED");
        review.setReviewedAt(LocalDateTime.now());

        peerReviewRepository.save(review);

        Submission submission = review.getSubmission();

        List<PeerReview> reviews =
                peerReviewRepository.findBySubmission(submission);

        long done = reviews.stream()
                .filter(r -> "COMPLETED".equals(r.getStatus()))
                .count();

        if (done < 2) {
            submission.setStatus("UNDER_REVIEW");
            submissionRepository.save(submission);
            return;
        }

        double finalScore = reviews.stream()
                .filter(r -> r.getScore() != null)
                .mapToInt(PeerReview::getScore)
                .average()
                .orElse(0);

        submission.setFinalScore(finalScore);
        submission.setStatus("COMPLETED");

        submissionRepository.save(submission);
    }

    public Submission getSubmission(Long submissionId) {

        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new BusinessException(404, "Not found"));

        User current = getCurrentUser();

        boolean isOwner = submission.getStudent().getId().equals(current.getId());

        boolean isReviewer = peerReviewRepository
                .findBySubmissionAndReviewer(submission, current)
                .isPresent();

        boolean isInstructor = submission.getAssignment()
                .getCourse()
                .getInstructor()
                .getId()
                .equals(current.getId());

        if (!(isOwner || isReviewer || isInstructor)) {
            throw new BusinessException(403, "Access denied");
        }

        return submission;
    }
}