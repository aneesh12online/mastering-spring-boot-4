package com.aneesh.observability;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "management.tracing.export.enabled=false")
@AutoConfigureRestTestClient
class GradeControllerTest {

    @Autowired
    private RestTestClient restTestClient;

    @Test
    void returnsGradeWithTraceId() {
        restTestClient.get().uri("/api/students/1/grade?score=92")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.grade").isEqualTo("A")
                .jsonPath("$.traceId").value(id -> assertThat((String) id).hasSize(32));
    }

    @Test
    void customMetricIsPublished() {
        restTestClient.get().uri("/api/students/1/grade?score=60").exchange();
        restTestClient.get().uri("/actuator/metrics/students.grades.calculated")
                .exchange()
                .expectStatus().isOk();
        restTestClient.get().uri("/actuator/metrics/students.grade")
                .exchange()
                .expectStatus().isOk();
    }
}
