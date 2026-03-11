package com.capgemini.java_dev.framework.hibernate_jpa_one_to_one.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import java.util.Objects;

@Entity
public class Department {

    @Id
    private int id;

    private String name;

    @OneToOne(cascade = CascadeType.ALL)
    private Student student;

    // Empty Constructor
    public Department() {
    }

    // Complete Constructor
    public Department(int id, String name, Student student) {
        this.id = id;
        this.name = name;
        this.student = student;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    // equals()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Department)) return false;
        Department that = (Department) o;
        return id == that.id &&
                Objects.equals(name, that.name) &&
                Objects.equals(student, that.student);
    }

    // hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(id, name, student);
    }

    // toString()
    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", student=" + student +
                '}';
    }
}