package com.aneesh.student.client;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ExternalStudentService {

    private final RestClient restClient;
    private final UserClient userClient;

    public ExternalStudentService(
            RestClient.Builder builder,
            UserClient userClient,
            @Value("${external.api.base-url:https://jsonplaceholder.typicode.com}") String baseUrl) {
        this.restClient = builder.baseUrl(baseUrl).build();
        this.userClient = userClient;
    }

    // Option 1: the fluent RestClient API
    public List<ExternalUser> fetchWithRestClient() {
        return restClient.get()
                .uri("/users")
                .retrieve()
                .body(new ParameterizedTypeReference<List<ExternalUser>>() {});
    }

    // Option 1b: RestClient with explicit error handling
    public ExternalUser fetchUser(long id) {
        return restClient.get()
                .uri("/users/{id}", id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                    throw new ExternalApiException(
                            "External user " + id + " not found (HTTP " + response.getStatusCode().value() + ")");
                })
                .body(ExternalUser.class);
    }

    // Option 2: a declarative HTTP service client
    public List<ExternalUser> fetchWithHttpInterface() {
        return userClient.getUsers();
    }
}
