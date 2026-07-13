package com.elearning.models.services;

import com.elearning.exceptions.BusinessException;
import com.elearning.models.entities.Course;
import com.elearning.models.entities.Enrollment;
import com.elearning.models.entities.User;
import com.elearning.models.repositories.CourseRepository;
import com.elearning.models.repositories.EnrollmentRepository;
import com.elearning.models.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException(401, "Unauthorized"));
    }

    @Transactional
    public Enrollment enrollCourse(Long courseId) {
        User currentUser = getCurrentUser();

        if (!"STUDENT".equals(currentUser.getRole())) {
            throw new BusinessException(403, "Only students can enroll in courses");
        }

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new BusinessException(404, "Course not found"));

        Optional<Enrollment> existing = enrollmentRepository.findByStudentAndCourse(currentUser, course);
        if (existing.isPresent()) {
            throw new BusinessException(409, "Already enrolled in this course");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(currentUser);
        enrollment.setCourse(course);
        enrollment.setEnrolledAt(LocalDateTime.now());
        enrollment.setStatus("ACTIVE");

        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getMyEnrollments() {
        User currentUser = getCurrentUser();
        return enrollmentRepository.findByStudent(currentUser);
    }
}
