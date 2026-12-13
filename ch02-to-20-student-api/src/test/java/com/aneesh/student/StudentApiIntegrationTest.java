package com.aneesh.student;

import com.aneesh.student.model.StudentRequest;
import com.aneesh.student.model.StudentResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class StudentApiIntegrationTest {

    @Autowired
    private RestTestClient restTestClient;

    @Test
    void createThenFetchStudent() {
        StudentResponse created = restTestClient.post().uri("/api/students")
                .body(new StudentRequest("Alice", "alice@example.com", "Physics"))
                .exchange()
                .expectStatus().isCreated()
                .expectBody(StudentResponse.class)
                .returnResult().getResponseBody();

        assertThat(created).isNotNull();

        restTestClient.get().uri("/api/students/{id}", created.id())
                .exchange()
                .expectStatus().isOk()
                .expectBody(StudentResponse.class)
                .value(student -> assertThat(student.name()).isEqualTo("Alice"));
    }

    @Test
    void healthEndpointIsUp() {
        restTestClient.get().uri("/actuator/health")
                .exchange()
                .expectStatus().isOk()
                .expectBody().jsonPath("$.status").isEqualTo("UP");
    }

    @Test
    void requestsRunOnVirtualThreads() {
        restTestClient.get().uri("/api/thread")
                .exchange()
                .expectStatus().isOk()
                .expectBody().jsonPath("$.virtual").isEqualTo(true);
    }

    @Test
    void prometheusEndpointIsExposed() {
        restTestClient.get().uri("/actuator/prometheus")
                .exchange()
                .expectStatus().isOk();
    }
}
