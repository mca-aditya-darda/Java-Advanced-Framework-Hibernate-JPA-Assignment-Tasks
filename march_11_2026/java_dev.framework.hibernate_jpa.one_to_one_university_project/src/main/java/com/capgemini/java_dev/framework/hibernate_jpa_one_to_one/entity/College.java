package com.capgemini.java_dev.framework.hibernate_jpa_one_to_one.entity;

import java.util.Objects;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
@Entity
public class College {

    @Id
    private int id;

    private String name;

    @OneToOne(cascade = CascadeType.ALL)
    private Department department;

    // Empty Constructor
    public College() {
    }

    // Complete Constructor
    public College(int id, String name, Department department) {
        this.id = id;
        this.name = name;
        this.department = department;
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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    // equals()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof College)) return false;
        College college = (College) o;
        return id == college.id &&
                Objects.equals(name, college.name) &&
                Objects.equals(department, college.department);
    }

    // hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(id, name, department);
    }

    // toString()
    @Override
    public String toString() {
        return "College{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department=" + department +
                '}';
    }
}