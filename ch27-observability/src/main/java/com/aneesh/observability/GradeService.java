package com.aneesh.observability;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.observation.annotation.Observed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class GradeService {

    private static final Logger log = LoggerFactory.getLogger(GradeService.class);

    private final Counter gradesCalculated;

    public GradeService(MeterRegistry meterRegistry) {
        this.gradesCalculated = Counter.builder("students.grades.calculated")
                .description("Number of grades calculated")
                .register(meterRegistry);
    }

    @Observed(name = "students.grade", contextualName = "calculate-grade")
    public String calculateGrade(long studentId, int score) {
        log.info("Calculating grade for student {}", studentId);
        gradesCalculated.increment();
        if (score >= 90) {
            return "A";
        }
        if (score >= 75) {
            return "B";
        }
        return score >= 50 ? "C" : "F";
    }
}
