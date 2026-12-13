package com.aneesh.observability;

import java.util.Map;

import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GradeController {

    private final GradeService gradeService;
    private final Tracer tracer;

    public GradeController(GradeService gradeService, Tracer tracer) {
        this.gradeService = gradeService;
        this.tracer = tracer;
    }

    @GetMapping("/api/students/{id}/grade")
    public Map<String, String> grade(@PathVariable long id, @RequestParam int score) {
        String grade = gradeService.calculateGrade(id, score);
        Span span = tracer.currentSpan();
        String traceId = span != null ? span.context().traceId() : "none";
        return Map.of("grade", grade, "traceId", traceId);
    }
}
