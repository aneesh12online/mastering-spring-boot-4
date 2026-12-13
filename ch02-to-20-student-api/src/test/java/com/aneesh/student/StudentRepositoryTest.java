package com.aneesh.student;

import com.aneesh.student.model.Student;
import com.aneesh.student.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.PageRequest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void findsStudentsByDepartment() {
        studentRepository.save(new Student("Alice", "alice@example.com", "Physics"));
        studentRepository.save(new Student("Bob", "bob@example.com", "Maths"));

        var page = studentRepository.findByDepartment("Physics", PageRequest.of(0, 10));

        assertThat(page.getContent()).extracting(Student::getName).containsExactly("Alice");
    }
}
