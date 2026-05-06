package com.main.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.main.entities.Course;
import com.main.entities.Enrollment;
import com.main.repositories.CourseRepository;
import com.main.repositories.EnrollmentRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class CourseServiceImplementation implements CourseService {

	@Autowired
	private CourseRepository courseRepository;

	@Autowired
	private EnrollmentRepository enrollmentRepository;

	// Inject EntityManager to force immediate flush
	@PersistenceContext
	private EntityManager entityManager;

	@Override
	@Transactional // Required for flush to work
	public boolean saveCourse(Course course) {
		try {
			courseRepository.save(course);
			entityManager.flush(); // ← Forces SQL to execute NOW inside try-catch
			return true;
		} catch (Exception e) {
			return false; // ← Now correctly catches the duplicate key exception
		}
	}

	@Override
	public List<Course> getAllCourses() {
		return courseRepository.findAll();
	}

	@Override
	public Course getCourseById(Long id) {
		return courseRepository.findById(id).orElse(null);
	}

	@Override
	public void deleteCourse(Long id) {
		if (courseRepository.existsById(id)) {
			courseRepository.deleteById(id);
		}
	}

	@Override
	public String enrollCourse(String name, String email, Long courseId) {
		Course course = courseRepository.findById(courseId).orElse(null);

		if (course == null) {
			return "error";
		}

		if (enrollmentRepository.existsByEmailAndCourse(email, course)) {
			return "duplicate";
		}

		enrollmentRepository.save(new Enrollment(name, email, course));
		return "success";
	}

	@Override
	public List<Enrollment> getAllEnrollments() {
		return enrollmentRepository.findAll();
	}
}