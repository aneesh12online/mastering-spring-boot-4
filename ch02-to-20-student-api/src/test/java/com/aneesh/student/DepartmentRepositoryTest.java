package com.aneesh.student;

import com.aneesh.student.catalog.Course;
import com.aneesh.student.catalog.Department;
import com.aneesh.student.catalog.DepartmentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class DepartmentRepositoryTest {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Test
    void savesCoursesThroughTheDepartment() {
        Department physics = new Department("Physics");
        physics.addCourse(new Course("Quantum Mechanics"));
        physics.addCourse(new Course("Thermodynamics"));
        departmentRepository.saveAndFlush(physics);

        var result = departmentRepository.findAllWithCourses();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCourses()).extracting(Course::getTitle)
                .containsExactlyInAnyOrder("Quantum Mechanics", "Thermodynamics");
    }
}
