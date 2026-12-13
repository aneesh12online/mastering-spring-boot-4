package com.aneesh.student;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class ActuatorTest {

    @Autowired
    private RestTestClient client;

    @Test
    void healthIncludesOurCustomIndicator() {
        client.get().uri("/actuator/health")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.status").isEqualTo("UP")
                .jsonPath("$.components.database.status").isEqualTo("UP")
                .jsonPath("$.components.database.details.students").isNumber();
    }

    @Test
    void kubernetesProbesAreAvailable() {
        client.get().uri("/actuator/health/liveness")
                .exchange().expectStatus().isOk()
                .expectBody().jsonPath("$.status").isEqualTo("UP");
        client.get().uri("/actuator/health/readiness")
                .exchange().expectStatus().isOk()
                .expectBody().jsonPath("$.status").isEqualTo("UP");
    }

    @Test
    void infoShowsApplicationDetails() {
        client.get().uri("/actuator/info")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.app.name").isEqualTo("Student Management API");
    }

    @Test
    void httpRequestMetricsExist() {
        client.get().uri("/hello").exchange().expectStatus().isOk();
        client.get().uri("/actuator/metrics/http.server.requests")
                .exchange()
                .expectStatus().isOk()
                .expectBody().jsonPath("$.name").isEqualTo("http.server.requests");
    }

    @Test
    void logLevelCanBeChangedAtRuntime() {
        client.post().uri("/actuator/loggers/com.aneesh.student")
                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .body("{\"configuredLevel\": \"DEBUG\"}")
                .exchange()
                .expectStatus().isNoContent();

        client.get().uri("/actuator/loggers/com.aneesh.student")
                .exchange()
                .expectBody().jsonPath("$.effectiveLevel").isEqualTo("DEBUG");

        client.post().uri("/actuator/loggers/com.aneesh.student")
                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .body("{\"configuredLevel\": null}")
                .exchange()
                .expectStatus().isNoContent();
    }

    @Test
    void requestIdIsEchoedBack() {
        client.get().uri("/hello")
                .header("X-Request-Id", "abc-123")
                .exchange()
                .expectHeader().valueEquals("X-Request-Id", "abc-123");

        client.get().uri("/hello")
                .exchange()
                .expectHeader().exists("X-Request-Id");
    }
}
