package com.devsenior.svacca.university.model.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "asignaturas")
public class Course {
    @Id
    @Column(name = "codigo")
    private String code;

    @Column(name = "nombre", nullable = false, length = 100)
    private String name;

    @Column(name = "creditos", nullable = false)
    private Integer credits;

    @ManyToMany(mappedBy = "courses")
    private List<Teacher> teachers; // un curso puede tener 1 ó muchos profesores

    @ManyToMany(mappedBy = "courses")
    private List<Student> students;// un curso puede tener 1 ó muhcos estudiantes

    public Course() {
    }
    
    public List<Student> getStudents() {
        return students;
    }
    public void setStudents(List<Student> students) {
        this.students = students;
    }
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getCredits() {
        return credits;
    }
    public void setCredits(Integer credits) {
        this.credits = credits;
    }
    public List<Teacher> getTeachers() {
        return teachers;
    }
    public void setTeachers(List<Teacher> teachers) {
        this.teachers = teachers;
    }    

    

}
