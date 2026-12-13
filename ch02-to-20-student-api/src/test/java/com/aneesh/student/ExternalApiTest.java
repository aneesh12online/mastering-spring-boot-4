package com.aneesh.student;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

import com.aneesh.student.client.ExternalApiException;
import com.aneesh.student.client.ExternalStudentService;
import com.aneesh.student.client.ExternalUser;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class ExternalApiTest {

    static HttpServer server;

    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry registry) throws IOException {
        server = HttpServer.create(new InetSocketAddress(0), 0);
        server.createContext("/users", exchange -> {
            String path = exchange.getRequestURI().getPath();
            int status = path.endsWith("/99") ? 404 : 200;
            String json = path.equals("/users")
                    ? "[{\"id\":1,\"name\":\"Leanne\",\"email\":\"l@example.com\",\"username\":\"Bret\"}]"
                    : "{\"id\":1,\"name\":\"Leanne\",\"email\":\"l@example.com\",\"username\":\"Bret\"}";
            byte[] body = (status == 404 ? "{}" : json).getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(status, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
        String url = "http://localhost:" + server.getAddress().getPort();
        registry.add("external.api.base-url", () -> url);
        registry.add("spring.http.serviceclient.jsonplaceholder.base-url", () -> url);
    }

    @AfterAll
    static void stop() {
        server.stop(0);
    }

    @Autowired
    private ExternalStudentService service;

    @Test
    void restClientReadsAList() {
        assertThat(service.fetchWithRestClient()).extracting(ExternalUser::username)
                .containsExactly("Bret");
    }

    @Test
    void httpInterfaceReadsTheSameList() {
        assertThat(service.fetchWithHttpInterface()).hasSize(1);
    }

    @Test
    void clientErrorsBecomeOurOwnException() {
        assertThatThrownBy(() -> service.fetchUser(99))
                .isInstanceOf(ExternalApiException.class)
                .hasMessageContaining("not found");
    }
}
