package com.aneesh.cloud.enrollment;

import com.aneesh.cloud.enrollment.StudentClient.Student;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {

    private final StudentClient studentClient;
    private final CircuitBreakerFactory<?, ?> circuitBreakerFactory;

    public EnrollmentService(StudentClient studentClient,
                             CircuitBreakerFactory<?, ?> circuitBreakerFactory) {
        this.studentClient = studentClient;
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    public Student findStudent(Long id) {
        return circuitBreakerFactory.create("studentService").run(
                () -> studentClient.getStudentById(id),
                throwable -> new Student(id, "Unknown student", "n/a"));
    }
}
