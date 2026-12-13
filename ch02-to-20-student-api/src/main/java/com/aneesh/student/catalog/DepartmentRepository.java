package com.aneesh.student.catalog;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    // One query instead of one extra query per department (the "N+1" problem)
    @Query("select distinct d from Department d left join fetch d.courses")
    List<Department> findAllWithCourses();
}
