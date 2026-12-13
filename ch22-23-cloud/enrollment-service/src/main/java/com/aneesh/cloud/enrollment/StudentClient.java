package com.aneesh.cloud.enrollment;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange("/students")
public interface StudentClient {

    record Student(Long id, String name, String email) {}

    @GetExchange("/{id}")
    Student getStudentById(@PathVariable Long id);
}
