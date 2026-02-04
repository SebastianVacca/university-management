package com.devsenior.svacca.university.model.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "docentes")
public class Teacher {

    @Id
    @Column(name = "cedula")
    private Long idDocument;

    @Column(name = "nombres", nullable =  false, length = 100)
    private String firstName;

    @Column(name = "apellidos", nullable =  false, length = 100)
    private String lastName;

    @Column(name = "titulo", length = 500)
    private String title;

    @ManyToOne//decorador para establecer la relacion de las entidades
    @JoinColumn(name = "numero_facultad", nullable = false)
    private Faculty faculty;//esta es la realcion o la llave foránea a facultad

    @ManyToMany
    @JoinTable(name = "asignaturas_docentes",
        joinColumns = @JoinColumn(name = "cedula_docente"),
        inverseJoinColumns = @JoinColumn(name = "codigo_asignatura")
    )
    private List<Course> courses;// un profesor puede tener 1 ó muhcos cursos

    public Teacher() {
    }
    
    public Long getIdDocument() {
        return idDocument;
    }
    public void setIdDocument(Long idDocument) {
        this.idDocument = idDocument;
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
    public List<Course> getCourses() {
        return courses;
    }
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public Faculty getFaculty() {
        return faculty;
    }
    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    
    
}
