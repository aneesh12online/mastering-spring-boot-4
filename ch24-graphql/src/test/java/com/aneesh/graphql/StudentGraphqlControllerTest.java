package com.aneesh.graphql;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.graphql.test.autoconfigure.GraphQlTest;
import org.springframework.graphql.test.tester.GraphQlTester;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.Mockito.when;

@GraphQlTest(StudentGraphqlController.class)
class StudentGraphqlControllerTest {

    @Autowired
    private GraphQlTester graphQlTester;

    @MockitoBean
    private StudentRepository studentRepository;

    @Test
    void queriesAllStudents() {
        when(studentRepository.findAll()).thenReturn(List.of(new Student("Alice", 21)));

        graphQlTester.document("{ students { name age } }")
                .execute()
                .path("students[0].name").entity(String.class).isEqualTo("Alice");
    }

    @Test
    void unknownStudentIsNull() {
        when(studentRepository.findById(42L)).thenReturn(Optional.empty());

        graphQlTester.document("{ studentById(id: 42) { name } }")
                .execute()
                .path("studentById").valueIsNull();
    }
}
