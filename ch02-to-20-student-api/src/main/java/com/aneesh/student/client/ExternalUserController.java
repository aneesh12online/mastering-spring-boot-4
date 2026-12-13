package com.aneesh.student.client;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/external")
public class ExternalUserController {

    private final ExternalStudentService externalStudentService;

    public ExternalUserController(ExternalStudentService externalStudentService) {
        this.externalStudentService = externalStudentService;
    }

    @GetMapping("/users")
    public List<ExternalUser> users() {
        return externalStudentService.fetchWithRestClient();
    }

    @GetMapping("/users/{id}")
    public ExternalUser user(@PathVariable long id) {
        return externalStudentService.fetchUser(id);
    }
}
