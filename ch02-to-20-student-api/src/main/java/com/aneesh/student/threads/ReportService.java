package com.aneesh.student.threads;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.aneesh.student.client.ExternalUser;
import com.aneesh.student.client.UserClient;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class ReportService {

    private final UserClient userClient;

    public ReportService(UserClient userClient) {
        this.userClient = userClient;
    }

    @Async
    public CompletableFuture<List<ExternalUser>> loadUsersAsync() {
        return CompletableFuture.completedFuture(userClient.getUsers());
    }
}
