package com.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.main.entities.Course;
import com.main.entities.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

	boolean existsByEmailAndCourse(String email, Course course);
}