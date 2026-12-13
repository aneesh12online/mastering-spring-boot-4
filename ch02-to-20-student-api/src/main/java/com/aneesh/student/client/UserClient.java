package com.aneesh.student.client;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange("/users")
public interface UserClient {

    @GetExchange
    List<ExternalUser> getUsers();

    @GetExchange("/{id}")
    ExternalUser getUser(@PathVariable Long id);
}
