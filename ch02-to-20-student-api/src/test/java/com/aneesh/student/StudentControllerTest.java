package com.aneesh.student;

import com.aneesh.student.exception.StudentNotFoundException;
import com.aneesh.student.model.Student;
import com.aneesh.student.service.StudentService;
import com.aneesh.student.web.StudentController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    @Test
    void getStudentReturnsJson() throws Exception {
        when(studentService.findById(1L))
                .thenReturn(new Student("John Doe", "john.doe@example.com", "Physics"));

        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"));
    }

    @Test
    void missingStudentReturnsProblemDetail() throws Exception {
        when(studentService.findById(100L)).thenThrow(new StudentNotFoundException(100L));

        mockMvc.perform(get("/api/students/100"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Student not found"))
                .andExpect(jsonPath("$.detail").value("Student with ID 100 not found"));
    }

    @Test
    void invalidStudentIsRejected() throws Exception {
        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "", "email": "not-an-email"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.email").exists());
    }

    @Test
    void wrongHttpMethodIsMethodNotAllowed() throws Exception {
        mockMvc.perform(delete("/api/students"))
                .andExpect(status().isMethodNotAllowed())
                .andExpect(jsonPath("$.status").value(405));
    }

    @Test
    void unknownIdTypeIsBadRequest() throws Exception {
        mockMvc.perform(get("/api/students/abc"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void unexpectedErrorsBecomeInternalError() throws Exception {
        when(studentService.findById(7L)).thenThrow(new IllegalStateException("boom"));

        mockMvc.perform(get("/api/students/7"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.detail").value("An unexpected error occurred"));
    }
}
