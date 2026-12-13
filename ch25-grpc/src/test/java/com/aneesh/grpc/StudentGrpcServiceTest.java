package com.aneesh.grpc;

import com.aneesh.grpc.proto.StudentRequest;
import com.aneesh.grpc.proto.StudentResponse;
import com.aneesh.grpc.proto.StudentServiceGrpc;
import io.grpc.StatusRuntimeException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.grpc.test.autoconfigure.AutoConfigureTestGrpcTransport;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.grpc.client.ImportGrpcClients;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@AutoConfigureTestGrpcTransport
@ImportGrpcClients(types = StudentServiceGrpc.StudentServiceBlockingStub.class)
class StudentGrpcServiceTest {

    @Autowired
    private StudentServiceGrpc.StudentServiceBlockingStub stub;

    @Test
    void returnsStudent() {
        StudentResponse response = stub.getStudent(StudentRequest.newBuilder().setId(1).build());
        assertThat(response.getName()).isEqualTo("Alice");
    }

    @Test
    void unknownStudentIsNotFound() {
        assertThatThrownBy(() -> stub.getStudent(StudentRequest.newBuilder().setId(9).build()))
                .isInstanceOf(StatusRuntimeException.class)
                .hasMessageContaining("NOT_FOUND");
    }
}
