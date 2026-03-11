package com.capgemini.java_dev.framework.hibernate_jpa_one_to_one.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import java.util.Objects;

@Entity
public class Student {

    @Id
    private int id;

    private String name;
    private String mailId;
    private long contactNumber;

    @OneToOne(cascade = CascadeType.ALL)
    private Project project;

    // Empty Constructor
    public Student() {
    }

    // Complete Constructor
    public Student(int id, String name, String mailId, long contactNumber, Project project) {
        this.id = id;
        this.name = name;
        this.mailId = mailId;
        this.contactNumber = contactNumber;
        this.project = project;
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


    public String getMailId() {
        return mailId;
    }

    public void setMailId(String mailId) {
        this.mailId = mailId;
    }


    public long getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(long contactNumber) {
        this.contactNumber = contactNumber;
    }


    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    // equals()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return id == student.id &&
                contactNumber == student.contactNumber &&
                Objects.equals(name, student.name) &&
                Objects.equals(mailId, student.mailId) &&
                Objects.equals(project, student.project);
    }

    // hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(id, name, mailId, contactNumber, project);
    }

    // toString()
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", mailId='" + mailId + '\'' +
                ", contactNumber=" + contactNumber +
                ", project=" + project +
                '}';
    }
}