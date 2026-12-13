package com.aneesh.student;

import java.util.Optional;

import com.aneesh.student.exception.StudentNotFoundException;
import com.aneesh.student.model.Student;
import com.aneesh.student.model.StudentRequest;
import com.aneesh.student.repository.StudentRepository;
import com.aneesh.student.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void findByIdReturnsStudent() {
        Student student = new Student("John Doe", "john.doe@example.com", "Physics");
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        Student result = studentService.findById(1L);

        assertThat(result.getEmail()).isEqualTo("john.doe@example.com");
    }

    @Test
    void findByIdThrowsWhenMissing() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.findById(99L))
                .isInstanceOf(StudentNotFoundException.class)
                .hasMessage("Student with ID 99 not found");
    }

    @Test
    void createSavesStudent() {
        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Student saved = studentService.create(
                new StudentRequest("Jane Doe", "jane@example.com", "Maths"));

        assertThat(saved.getName()).isEqualTo("Jane Doe");
    }
}
