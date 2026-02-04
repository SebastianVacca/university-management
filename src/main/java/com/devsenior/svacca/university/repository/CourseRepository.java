package com.devsenior.svacca.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.svacca.university.model.entity.Course;

public interface CourseRepository extends JpaRepository<Course, String> {

}
