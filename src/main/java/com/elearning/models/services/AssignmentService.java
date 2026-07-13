package com.elearning.models.services;

import com.elearning.exceptions.BusinessException;
import com.elearning.models.dto.AssignmentRequest;
import com.elearning.models.dto.AssignmentResponse;
import com.elearning.models.entities.Assignment;
import com.elearning.models.entities.Course;
import com.elearning.models.entities.Lesson;
import com.elearning.models.entities.User;
import com.elearning.models.repositories.AssignmentRepository;
import com.elearning.models.repositories.CourseRepository;
import com.elearning.models.repositories.LessonRepository;
import com.elearning.models.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;
    private final UserRepository userRepository;

    public User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException(401, "Unauthorized"));
    }

    @Transactional
    public AssignmentResponse createAssignment(AssignmentRequest request) {
        User currentUser = getCurrentUser();

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new BusinessException(404, "Course not found"));

        // Validate that current user is the instructor of this course
        if (!course.getInstructor().getId().equals(currentUser.getId())) {
            throw new BusinessException(403, "Only the instructor of this course can create assignments");
        }

        Lesson lesson = null;
        if (request.getLessonId() != null) {
            lesson = lessonRepository.findById(request.getLessonId())
                    .orElseThrow(() -> new BusinessException(404, "Lesson not found"));
            if (!lesson.getCourse().getId().equals(course.getId())) {
                throw new BusinessException(400, "Lesson does not belong to the specified course");
            }
        }

        if (request.getTitle() == null || request.getTitle().trim().length() < 5 || request.getTitle().trim().length() > 255) {
            throw new BusinessException(400, "Title must be between 5 and 255 characters");
        }

        if (request.getDueDate() == null || request.getDueDate().isBefore(LocalDateTime.now())) {
            throw new BusinessException(400, "Due date must be in the future");
        }

        if (request.getMaxScore() == null || request.getMaxScore() < 0 || request.getMaxScore() > 100) {
            throw new BusinessException(400, "Max score must be between 0 and 100");
        }

        Assignment assignment = new Assignment();
        assignment.setTitle(request.getTitle());
        assignment.setDescription(request.getDescription());
        assignment.setDueDate(request.getDueDate());
        assignment.setMaxScore(request.getMaxScore());
        assignment.setLesson(lesson);
        assignment.setCourse(course);
        assignment.setCreatedAt(LocalDateTime.now());

        Assignment saved = assignmentRepository.save(assignment);
        return mapToResponse(saved);
    }

    public List<AssignmentResponse> getAssignmentsByCourse(Long courseId) {
        // Enrolled students or instructors of the course can view assignments
        User currentUser = getCurrentUser();
        // Just checking course existence
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new BusinessException(404, "Course not found"));

        return assignmentRepository.findByCourseId(courseId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public AssignmentResponse getAssignmentById(Long id) {
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "Assignment not found"));
        return mapToResponse(assignment);
    }

    private AssignmentResponse mapToResponse(Assignment assignment) {
        AssignmentResponse response = new AssignmentResponse();
        response.setId(assignment.getId());
        response.setTitle(assignment.getTitle());
        response.setDescription(assignment.getDescription());
        response.setDueDate(assignment.getDueDate());
        response.setMaxScore(assignment.getMaxScore());
        response.setLessonId(assignment.getLesson() != null ? assignment.getLesson().getId() : null);
        response.setCourseId(assignment.getCourse().getId());
        response.setCreatedAt(assignment.getCreatedAt());
        return response;
    }
}
