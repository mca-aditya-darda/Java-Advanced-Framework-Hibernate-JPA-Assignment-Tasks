package com.capgemini.java_dev.framework.hibernate_jpa_one_to_many.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.Objects;

@Entity
public class Department {

    @Id
    private int id;

    private String name;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "department_id")
    private List<Student> students;

    // Empty Constructor
    public Department() {
    }

    // Complete Constructor
    public Department(int id, String name, List<Student> students) {
        this.id = id;
        this.name = name;
        this.students = students;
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


    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    // equals()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Department)) return false;
        Department that = (Department) o;
        return id == that.id &&
                Objects.equals(name, that.name) &&
                Objects.equals(students, that.students);
    }

    // hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(id, name, students);
    }

    // toString()
    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", students=" + students +
                '}';
    }
}