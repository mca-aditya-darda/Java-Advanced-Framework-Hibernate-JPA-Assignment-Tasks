package com.capgemini.java_dev.framework.hibernate_jpa_one_to_many.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.Objects;

@Entity
public class College {

    @Id
    private int id;

    private String name;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "college_id")
    private List<Department> departments;

    // Empty Constructor
    public College() {
    }

    // Complete Constructor
    public College(int id, String name, List<Department> departments) {
        this.id = id;
        this.name = name;
        this.departments = departments;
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


    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    // equals()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof College)) return false;
        College college = (College) o;
        return id == college.id &&
                Objects.equals(name, college.name) &&
                Objects.equals(departments, college.departments);
    }

    // hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(id, name, departments);
    }

    // toString()
    @Override
    public String toString() {
        return "College{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", departments=" + departments +
                '}';
    }
}