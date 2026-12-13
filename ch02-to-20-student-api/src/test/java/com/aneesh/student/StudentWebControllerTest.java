package com.aneesh.student;

import java.util.List;

import com.aneesh.student.model.Student;
import com.aneesh.student.service.StudentService;
import com.aneesh.student.web.StudentWebController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(StudentWebController.class)
class StudentWebControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    @Test
    void listShowsStudents() throws Exception {
        when(studentService.findAll())
                .thenReturn(List.of(new Student("Alice", "alice@example.com", "Physics")));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(view().name("students"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("alice@example.com")));
    }

    @Test
    void validFormRedirectsToList() throws Exception {
        mockMvc.perform(post("/students")
                        .param("name", "Bob")
                        .param("email", "bob@example.com")
                        .param("department", "Maths"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/students"));
    }

    @Test
    void invalidFormShowsErrors() throws Exception {
        mockMvc.perform(post("/students")
                        .param("name", "")
                        .param("email", "bad"))
                .andExpect(status().isOk())
                .andExpect(view().name("create_student"))
                .andExpect(model().attributeHasFieldErrors("student", "name", "email"));
    }

    @Test
    void deleteUsesPost() throws Exception {
        mockMvc.perform(post("/students/5/delete"))
                .andExpect(redirectedUrl("/students"));
        verify(studentService).delete(5L);
    }
}
