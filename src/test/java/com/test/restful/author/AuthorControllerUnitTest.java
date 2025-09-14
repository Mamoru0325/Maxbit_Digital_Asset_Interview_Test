package com.test.restful.author;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.test.restful.controller.AuthorController;
import com.test.restful.dto.author.req.AuthorCreateReq;
import com.test.restful.dto.author.res.AuthorCreateRes;
import com.test.restful.dto.author.res.AuthorSearchRes;
import com.test.restful.dto.author.res.AuthorViewRes;
import com.test.restful.service.author.AuthorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthorController.class)
public class AuthorControllerUnitTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AuthorService authorService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void create() throws Exception {
        AuthorCreateReq req = new AuthorCreateReq("Soo Hyoung", "Han", "tls123");
        AuthorCreateRes res = new AuthorCreateRes(1L, "Soo Hyoung", "Han", "tls123");

        when(authorService.create(any(AuthorCreateReq.class))).thenReturn(res);

        mockMvc.perform(post("/authors/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.firstName", is("Soo Hyoung")))
                .andExpect(jsonPath("$.lastName", is("Han")))
                .andExpect(jsonPath("$.alias", is("tls123")));
    }

    @Test
    void list() throws Exception {
        List<AuthorSearchRes> authors = List.of(
                new AuthorSearchRes(1L, "Soo Hyoung", "Han", "tls123"),
                new AuthorSearchRes(2L, "Dokebi", "King", "Fourth Wall")
        );
        Page<AuthorSearchRes> page = new PageImpl<>(authors, PageRequest.of(0, 10), authors.size());

        when(authorService.list(any(), any(), any())).thenReturn(page);

        mockMvc.perform(get("/authors/")
                        .param("keyword", "")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(2)))
                .andExpect(jsonPath("$.content[0].firstName", is("Soo Hyoung")))
                .andExpect(jsonPath("$.content[1].firstName", is("Dokebi")));
    }

    @Test
    void view() throws Exception {
        AuthorViewRes res = new AuthorViewRes(
                1L,
                "Soo Hyoung",
                "Han",
                "tls123"
        );
        when(authorService.view(anyLong())).thenReturn(res);

        mockMvc.perform(get("/authors/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.firstName", is("Soo Hyoung")))
                .andExpect(jsonPath("$.lastName", is("Han")))
                .andExpect(jsonPath("$.alias", is("tls123")));
    }

    @Test
    void update() throws Exception {
        AuthorCreateReq req = new AuthorCreateReq("Soo Hyoung", "Han", "tls123");
        AuthorCreateRes res = new AuthorCreateRes(1L, "Han", "Soo Hyoung", "tls123");

        when(authorService.update(anyLong(), any(AuthorCreateReq.class))).thenReturn(res);

        mockMvc.perform(patch("/authors/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.firstName", is("Han")))
                .andExpect(jsonPath("$.lastName", is("Soo Hyoung")))
                .andExpect(jsonPath("$.alias", is("tls123")));
    }

    @Test
    void deleteTest() throws Exception {
        mockMvc.perform(delete("/authors/")
                        .param("id", "1"))
                .andExpect(status().isOk());
    }
}
