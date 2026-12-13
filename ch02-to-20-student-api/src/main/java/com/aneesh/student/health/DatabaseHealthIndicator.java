package com.aneesh.student.health;

import com.aneesh.student.repository.StudentRepository;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class DatabaseHealthIndicator implements HealthIndicator {

    private final StudentRepository studentRepository;

    public DatabaseHealthIndicator(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Health health() {
        try {
            long count = studentRepository.count();
            return Health.up().withDetail("students", count).build();
        } catch (Exception ex) {
            return Health.down(ex).build();
        }
    }
}
