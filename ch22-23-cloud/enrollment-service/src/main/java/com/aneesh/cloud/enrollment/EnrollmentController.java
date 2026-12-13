package com.aneesh.cloud.enrollment;

import java.util.Map;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/{studentId}")
    public Map<String, Object> enroll(@PathVariable Long studentId,
                                      @RequestParam String course) {
        var student = enrollmentService.findStudent(studentId);
        return Map.of("student", student, "course", course, "status", "ENROLLED");
    }
}
