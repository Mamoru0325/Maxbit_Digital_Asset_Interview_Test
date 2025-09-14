package com.test.restful.author;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.test.restful.dto.author.req.AuthorCreateReq;
import com.test.restful.entity.Author;
import com.test.restful.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class AuthorControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        authorRepository.deleteAll();
    }

    @Test
    void create() throws Exception {
        AuthorCreateReq req = new AuthorCreateReq("Soo Hyoung", "Han", "tls123");

        mockMvc.perform(post("/authors/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Soo Hyoung"))
                .andExpect(jsonPath("$.lastName").value("Han"))
                .andExpect(jsonPath("$.alias").value("tls123"));
    }

    @Test
    void list() throws Exception {
        Author a1 = new Author(
                null,
                "Soo Hyoung",
                "Han",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        Author a2 = new Author(
                null,
                "Dokebi",
                "King",
                "Fourth Wall",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        authorRepository.save(a1);
        authorRepository.save(a2);

        mockMvc.perform(get("/authors/")
                        .param("keyword", "")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2));
    }

    @Test
    void view() throws Exception {
        Author a1 = new Author(
                null,
                "Soo",
                "Hyoung",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        a1 = authorRepository.save(a1);

        mockMvc.perform(get("/authors/{id}", a1.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Soo"));
    }

    @Test
    void update() throws Exception {
        Author a1 = new Author(
                null, "Soo Hyoung",
                "Han",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        a1 = authorRepository.save(a1);

        AuthorCreateReq req = new AuthorCreateReq("Han", "Soo Hyoung", "tls123");

        mockMvc.perform(patch("/authors/{id}", a1.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Han"))
                .andExpect(jsonPath("$.lastName").value("Soo Hyoung"))
                .andExpect(jsonPath("$.alias").value("tls123"));
    }

    @Test
    void deleteTest() throws Exception {
        Author a1 = new Author(
                null,
                "Soo",
                "Hyoung",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        a1 = authorRepository.save(a1);

        mockMvc.perform(delete("/authors/")
                        .param("id", String.valueOf(a1.getId())))
                .andExpect(status().isOk());

        Author deleted = authorRepository.findById(a1.getId()).orElseThrow();
        assert deleted.getDeletedAt() != null;
    }
}