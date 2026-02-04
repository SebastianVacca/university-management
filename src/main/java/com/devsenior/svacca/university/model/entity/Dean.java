package com.devsenior.svacca.university.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name= "decanos")
public class Dean {
    @Id
    @Column(name = "cedula")
    private Long idDocument;

    @Column(name = "nombres", nullable = false, length = 100)
    private String name;

    @Column(name = "apellidos", nullable = false, length = 100)
    private String lastName;

    @Column(name = "celular", nullable = false, length = 15)
    private String phone;

    @OneToOne(mappedBy = "dean")// este decorador permite decirle a la base de datos cual es la relación que hay entre las entidades, de esta manera se crea la FK, mappedBy expone el mapeo hacia la tabla que la incluye como FK
    private Faculty faculty;// un decano puede solamente dirigir un facultad

    public Dean() {
    }
    
    public Long getIdDocument() {
        return idDocument;
    }
    public void setIdDocument(Long idDocument) {
        this.idDocument = idDocument;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public Faculty getFaculty() {
        return faculty;
    }
    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    
}
