package com.aneesh.student.catalog;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    protected Course() {
    }

    public Course(String title) {
        this.title = title;
    }

    void setDepartment(Department department) {
        this.department = department;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public Department getDepartment() { return department; }
}
