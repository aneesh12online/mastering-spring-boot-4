package com.aneesh.student;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

import com.aneesh.student.model.StudentRequest;
import com.aneesh.student.repository.StudentRepository;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class PagingTest {

    @Autowired
    private RestTestClient client;

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void emptyTheTable() {
        studentRepository.deleteAll();
    }

    @Test
    void returnsSortedPagesWithMetadata() {
        for (String name : new String[] {"Carol", "Alice", "Eve", "Bob", "Dave", "Frank", "Grace"}) {
            client.post().uri("/api/students")
                    .body(new StudentRequest(name, name.toLowerCase() + "@page.test", "Maths"))
                    .exchange().expectStatus().isCreated();
        }

        client.get().uri("/api/students?page=0&size=5&sortBy=name")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.content.length()").isEqualTo(5)
                .jsonPath("$.content[0].name").isEqualTo("Alice")
                .jsonPath("$.page.size").isEqualTo(5)
                .jsonPath("$.page.number").isEqualTo(0)
                .jsonPath("$.page.totalElements").isEqualTo(7)
                .jsonPath("$.page.totalPages").isEqualTo(2);

        client.get().uri("/api/students?page=0&size=2&sortBy=name&direction=desc")
                .exchange()
                .expectBody()
                .jsonPath("$.content[0].name").isEqualTo("Grace");
    }
}
