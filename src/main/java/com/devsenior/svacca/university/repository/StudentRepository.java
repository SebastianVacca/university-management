package com.devsenior.svacca.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.svacca.university.model.entity.Student;

public interface StudentRepository extends JpaRepository<Student, String> {

}
