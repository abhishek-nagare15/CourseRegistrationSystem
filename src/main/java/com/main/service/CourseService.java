package com.main.service;

import java.util.List;
import com.main.entities.Course;
import com.main.entities.Enrollment;

public interface CourseService {

	boolean saveCourse(Course course);

	List<Course> getAllCourses();

	Course getCourseById(Long id);

	void deleteCourse(Long id);

	String enrollCourse(String name, String email, Long courseId); // Returns status string

	List<Enrollment> getAllEnrollments();
}