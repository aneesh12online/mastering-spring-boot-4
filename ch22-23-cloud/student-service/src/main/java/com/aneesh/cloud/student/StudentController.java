package com.aneesh.cloud.student;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

    public record Student(Long id, String name, String email) {}

    private static final Map<Long, Student> STUDENTS = Map.of(
            1L, new Student(1L, "Alice", "alice@example.com"),
            2L, new Student(2L, "Bob", "bob@example.com"));

    private final String welcomeMessage;
    private final String port;

    public StudentController(
            @Value("${student.welcome-message:Hello from student-service}") String welcomeMessage,
            @Value("${server.port}") String port) {
        this.welcomeMessage = welcomeMessage;
        this.port = port;
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id,
                              @RequestHeader(value = "X-Gateway", required = false) String via) {
        Student student = STUDENTS.get(id);
        if (student == null) {
            throw new StudentNotFoundException(id);
        }
        return student;
    }

    @GetMapping("/welcome")
    public Map<String, String> welcome() {
        return Map.of("message", welcomeMessage, "port", port);
    }
}
