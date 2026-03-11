package com.capgemini.java_dev.framework.hibernate_jpa_one_to_many.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.Objects;

@Entity
public class University {

    @Id
    private int id;

    private String name;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "university_id")
    private List<College> colleges;

    // Empty Constructor
    public University() {
    }

    // Complete Constructor
    public University(int id, String name, List<College> colleges) {
        this.id = id;
        this.name = name;
        this.colleges = colleges;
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


    public List<College> getColleges() {
        return colleges;
    }

    public void setColleges(List<College> colleges) {
        this.colleges = colleges;
    }

    // equals()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof University)) return false;
        University that = (University) o;
        return id == that.id &&
                Objects.equals(name, that.name) &&
                Objects.equals(colleges, that.colleges);
    }

    // hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(id, name, colleges);
    }

    // toString()
    @Override
    public String toString() {
        return "University{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", colleges=" + colleges +
                '}';
    }
}