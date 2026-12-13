package com.aneesh.student.repository;

import java.util.Optional;

import com.aneesh.student.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    Page<Student> findByDepartment(String department, Pageable pageable);
}
