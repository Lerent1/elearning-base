package com.elearning.models.repositories;

import com.elearning.models.entities.Enrollment;
import com.elearning.models.entities.User;
import com.elearning.models.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    Optional<Enrollment> findByStudentAndCourse(User student, Course course);
    List<Enrollment> findByStudent(User student);
    List<Enrollment> findByCourseAndStatus(Course course, String status);
}
