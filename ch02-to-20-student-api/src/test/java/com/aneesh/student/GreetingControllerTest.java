package com.aneesh.student;

import com.aneesh.student.di.CasualGreeter;
import com.aneesh.student.di.FormalGreeter;
import com.aneesh.student.di.GreetingController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GreetingController.class)
@Import({CasualGreeter.class, FormalGreeter.class})
class GreetingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void primaryGreeterIsInjectedByDefault() throws Exception {
        mockMvc.perform(get("/greet").param("name", "John"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, John!"));
    }

    @Test
    void qualifierSelectsTheFormalGreeter() throws Exception {
        mockMvc.perform(get("/greet/formal").param("name", "John"))
                .andExpect(content().string("Good day, John. Welcome."));
    }
}
