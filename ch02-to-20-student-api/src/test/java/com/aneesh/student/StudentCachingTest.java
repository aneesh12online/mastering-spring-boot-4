package com.aneesh.student;

import com.aneesh.student.exception.StudentNotFoundException;
import com.aneesh.student.model.Student;
import com.aneesh.student.model.StudentRequest;
import com.aneesh.student.repository.StudentRepository;
import com.aneesh.student.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@SpringBootTest
class StudentCachingTest {

    @Autowired
    private StudentService studentService;

    @MockitoSpyBean
    private StudentRepository studentRepository;

    @Test
    void secondReadComesFromTheCache() {
        Student created = studentService.create(
                new StudentRequest("Cache Carl", "carl@cache.test", "Maths"));

        studentService.findById(created.getId());
        studentService.findById(created.getId());

        verify(studentRepository, times(1)).findById(created.getId());
    }

    @Test
    void deleteEvictsTheCacheEntry() {
        Student created = studentService.create(
                new StudentRequest("Cache Dana", "dana@cache.test", "Maths"));
        Long id = created.getId();

        assertThat(studentService.findById(id).getName()).isEqualTo("Cache Dana");
        studentService.delete(id);

        assertThatThrownBy(() -> studentService.findById(id))
                .isInstanceOf(StudentNotFoundException.class);
    }
}
