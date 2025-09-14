package com.test.restful.book;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.test.restful.controller.BookController;
import com.test.restful.dto.author.req.AuthorCreateReq;
import com.test.restful.dto.author.res.AuthorCreateRes;
import com.test.restful.dto.book.req.BookCreateReq;
import com.test.restful.dto.book.res.BookCreateRes;
import com.test.restful.dto.book.res.BookSearchRes;
import com.test.restful.dto.book.res.BookViewRes;
import com.test.restful.entity.Author;
import com.test.restful.service.author.AuthorService;
import com.test.restful.service.book.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
public class BookControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private BookService bookService;

    @MockitoBean
    private AuthorService authorService;

    private Author author;
    private AuthorCreateRes authorC;
    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        authorC = new AuthorCreateRes(1L, "Soo Hyoung", "Han", "tls123");
        author = new Author(
                1L,
                "Soo Hyoung",
                "Han",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        Mockito.when(authorService.create(any(AuthorCreateReq.class))).thenReturn(authorC);
        Mockito.when(authorService.findById(eq(1L))).thenReturn(author);
    }

    @Test
    void create() throws Exception {
        BookCreateReq req = new BookCreateReq(
                "3วิธี",
                "Three Way",
                "tls123",
                authorC.getId()
        );

        BookCreateRes res = new BookCreateRes(
                1L,
                "3วิธี",
                "Three Way",
                "tls123",
                author
        );

        Mockito.when(bookService.create(any(BookCreateReq.class))).thenReturn(res);

        mockMvc.perform(post("/books/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nameEng").value("Three Way"));
    }

    @Test
    void findAll() throws Exception {
        BookSearchRes book1 = new BookSearchRes(
                1L,
                "3วิธี",
                "Three Way",
                "tls123"
        );

        Page<BookSearchRes> page = new PageImpl<>(List.of(book1), PageRequest.of(0, 10), 1);
        Mockito.when(bookService.list(anyString(), anyInt(), anyInt())).thenReturn(page);

        mockMvc.perform(get("/books/")
                        .param("keyword", "")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.content[0].nameEng").value("Three Way"));
    }

    @Test
    void findById() throws Exception {
        BookViewRes res = new BookViewRes(
                1L,
                "3วิธี",
                "Three Way",
                "tls123",
                author
        );

        Mockito.when(bookService.findById(eq(1L))).thenReturn(res);

        mockMvc.perform(get("/books/{id}", 1)
                        .param("id", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nameEng").value("Three Way"));
    }

    @Test
    void update() throws Exception {
        BookCreateReq req = new BookCreateReq(
                "3วิธี2",
                "Three Way2",
                "TLS123",
                authorC.getId()
        );

        BookCreateRes res = new BookCreateRes(
                1L,
                "3วิธี2",
                "Three Way2",
                "TLS123",
                author
        );

        Mockito.when(bookService.update(eq(1L), any(BookCreateReq.class))).thenReturn(res);

        mockMvc.perform(patch("/books/{id}", 1)
                        .param("id", "1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nameEng").value("Three Way2"));
    }

    @Test
    void deleteById() throws Exception {
        Mockito.doNothing().when(bookService).deleteById(1L);

        mockMvc.perform(delete("/books/{id}", 1)
                        .param("id", "1"))
                .andExpect(status().isOk());
    }
}