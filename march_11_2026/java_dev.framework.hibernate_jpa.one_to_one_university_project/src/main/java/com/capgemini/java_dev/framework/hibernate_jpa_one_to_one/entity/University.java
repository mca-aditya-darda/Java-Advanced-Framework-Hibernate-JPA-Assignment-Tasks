package com.capgemini.java_dev.framework.hibernate_jpa_one_to_one.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import java.util.Objects;

@Entity
public class University {

    @Id
    private int id;

    private String name;

    @OneToOne(cascade = CascadeType.ALL)
    private College college;

    // Empty Constructor
    public University() {
    }

    // Complete Constructor
    public University(int id, String name, College college) {
        this.id = id;
        this.name = name;
        this.college = college;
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

    public College getCollege() {
        return college;
    }

    public void setCollege(College college) {
        this.college = college;
    }

    // equals()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof University)) return false;
        University that = (University) o;
        return id == that.id &&
                Objects.equals(name, that.name) &&
                Objects.equals(college, that.college);
    }

    // hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(id, name, college);
    }

    // toString()
    @Override
    public String toString() {
        return "University{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", college=" + college +
                '}';
    }
}