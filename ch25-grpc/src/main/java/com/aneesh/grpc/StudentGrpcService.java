package com.aneesh.grpc;

import java.util.List;

import com.aneesh.grpc.proto.ListStudentsRequest;
import com.aneesh.grpc.proto.StudentRequest;
import com.aneesh.grpc.proto.StudentResponse;
import com.aneesh.grpc.proto.StudentServiceGrpc;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class StudentGrpcService extends StudentServiceGrpc.StudentServiceImplBase {

    private static final List<StudentResponse> STUDENTS = List.of(
            student(1, "Alice", "alice@example.com", "Computer Science"),
            student(2, "Bob", "bob@example.com", "Physics"));

    @Override
    public void getStudent(StudentRequest request,
                           StreamObserver<StudentResponse> responseObserver) {
        STUDENTS.stream()
                .filter(s -> s.getId() == request.getId())
                .findFirst()
                .ifPresentOrElse(s -> {
                    responseObserver.onNext(s);
                    responseObserver.onCompleted();
                }, () -> responseObserver.onError(Status.NOT_FOUND
                        .withDescription("Student " + request.getId() + " not found")
                        .asRuntimeException()));
    }

    @Override
    public void listStudents(ListStudentsRequest request,
                             StreamObserver<StudentResponse> responseObserver) {
        STUDENTS.stream()
                .filter(s -> request.getDepartment().isEmpty()
                        || s.getCourse().equals(request.getDepartment()))
                .forEach(responseObserver::onNext);
        responseObserver.onCompleted();
    }

    private static StudentResponse student(long id, String name, String email, String course) {
        return StudentResponse.newBuilder()
                .setId(id).setName(name).setEmail(email).setCourse(course)
                .build();
    }
}
