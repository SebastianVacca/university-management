package com.devsenior.svacca.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.svacca.university.model.entity.Faculty;

public interface FacultyRepository extends JpaRepository<Faculty, Integer> {

}
