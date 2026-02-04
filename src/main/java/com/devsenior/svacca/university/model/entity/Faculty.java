package com.devsenior.svacca.university.model.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "facultades")
public class Faculty {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "numero")
    private Integer number;

    @Column(name = "nombre", nullable = false, length = 100)
    private String name;

    @Column(name = "ubicacion", length = 250)
    private String location;

    @OneToMany(mappedBy = "faculty")//decorador de como es la relacion de las entidades
    private List<Teacher> teachers;//una facultad puede tener 1 ó muhcos docentes

    @OneToOne// este decorador permite decirle a la base de datos cual es la relación que hay entre las entidades, de esta manera se crea la FK
    @JoinColumn(name = "cedula_decano", nullable = false)
    private Dean dean;//una facultad solo puede tener un decano

    public Faculty() {
    }
    
    public Integer getNumber() {
        return number;
    }
    public void setNumber(Integer number) {
        this.number = number;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public List<Teacher> getTeachers() {
        return teachers;
    }
    public void setTeachers(List<Teacher> teachers) {
        this.teachers = teachers;
    }
    public Dean getDean() {
        return dean;
    }
    public void setDean(Dean dean) {
        this.dean = dean;
    }  
    
    

    

}
