package com.devsenior.svacca.university.model.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "estudiantes")
public class Student {

    @Id
    @Column(name = "codigo")
    private String code;

    @Column(name = "nombres", nullable = false, length = 100)
    private String firstName;

    @Column(name = "apellidos", nullable = false, length = 100)
    private String lastName;

    @Column(name = "direccion", length = 1000)
    private String address;

    @ManyToMany
    @JoinTable(name = "asignaturas_estudiantes",
        joinColumns = @JoinColumn(name = "codigo_estudiante"),
        inverseJoinColumns = @JoinColumn(name = "codigo_asignatura")
    )
    private List<Course> courses;//un estudiante puede tener 1 ó muhcos cursos
   
    public Student() {
    }
    
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public List<Course> getCourses() {
        return courses;
    }
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }   
     
}
