package com.aneesh.student;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

import com.aneesh.student.client.ExternalUser;
import com.aneesh.student.client.UserClient;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class UserClientTest {

    static HttpServer server;

    @DynamicPropertySource
    static void baseUrl(DynamicPropertyRegistry registry) throws IOException {
        server = HttpServer.create(new InetSocketAddress(0), 0);
        server.createContext("/users/1", exchange -> {
            byte[] body = """
                    {"id": 1, "name": "Leanne Graham", "email": "leanne@example.com",
                     "username": "Bret"}
                    """.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
        registry.add("spring.http.serviceclient.jsonplaceholder.base-url",
                () -> "http://localhost:" + server.getAddress().getPort());
    }

    @AfterAll
    static void stop() {
        server.stop(0);
    }

    @Autowired
    private UserClient userClient;

    @Test
    void callsConfiguredBaseUrl() {
        ExternalUser user = userClient.getUser(1L);
        assertThat(user.username()).isEqualTo("Bret");
    }
}
