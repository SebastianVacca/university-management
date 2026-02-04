package com.devsenior.svacca.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.svacca.university.model.entity.Dean;

public interface DeanRepository extends JpaRepository<Dean, Long> {

}
