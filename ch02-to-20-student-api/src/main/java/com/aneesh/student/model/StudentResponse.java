package com.aneesh.student.model;

public record StudentResponse(Long id, String name, String email, String department) {

    public static StudentResponse from(Student student) {
        return new StudentResponse(student.getId(), student.getName(),
                student.getEmail(), student.getDepartment());
    }
}
