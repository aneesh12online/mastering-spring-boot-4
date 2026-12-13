package com.aneesh.student;

import com.aneesh.student.model.Student;
import com.aneesh.student.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestPropertySource(properties = {
        "spring.flyway.enabled=true",
        "spring.jpa.hibernate.ddl-auto=validate"})
class FlywayMigrationTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void migrationCreatesStudentTable() {
        Student saved = studentRepository.save(new Student("Bob", "bob@example.com", "Maths"));
        assertThat(saved.getId()).isNotNull();
    }
}
