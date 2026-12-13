package com.aneesh.student;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class FileUploadTest {

    @TempDir
    static Path uploadDir;

    @DynamicPropertySource
    static void uploadDir(DynamicPropertyRegistry registry) {
        registry.add("file.upload-dir", () -> uploadDir.toString());
    }

    @Autowired
    private MockMvc mockMvc;

    @Test
    void uploadsThenDownloadsAFile() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
                "file", "notes.pdf", "application/pdf", "hello".getBytes());

        mockMvc.perform(multipart("/api/students/files/upload").file(file))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("File uploaded successfully: notes.pdf"));

        mockMvc.perform(get("/api/students/files/download/notes.pdf"))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Disposition", "attachment; filename=\"notes.pdf\""))
                .andExpect(content().bytes("hello".getBytes()));
    }

    @Test
    void rejectsUnsupportedTypes() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
                "file", "run.exe", "application/octet-stream", "x".getBytes());

        mockMvc.perform(multipart("/api/students/files/upload").file(file))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsPathTraversal() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
                "file", "../evil.pdf", "application/pdf", "x".getBytes());

        mockMvc.perform(multipart("/api/students/files/upload").file(file))
                .andExpect(status().isBadRequest());
    }
}
