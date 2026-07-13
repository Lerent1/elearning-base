package com.elearning.models.repositories;

import com.elearning.models.entities.Submission;
import com.elearning.models.entities.Assignment;
import com.elearning.models.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    Optional<Submission> findByAssignmentAndStudent(Assignment assignment, User student);
    List<Submission> findByStudent(User student);
    List<Submission> findByStatus(String status);
}
