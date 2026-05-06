package com.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.main.entities.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

}
