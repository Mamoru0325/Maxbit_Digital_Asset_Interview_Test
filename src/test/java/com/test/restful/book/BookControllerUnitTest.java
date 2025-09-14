package com.test.restful.book;

import com.test.restful.controller.BookController;
import com.test.restful.dto.book.req.BookCreateReq;
import com.test.restful.dto.book.res.BookCreateRes;
import com.test.restful.dto.book.res.BookSearchRes;
import com.test.restful.dto.book.res.BookViewRes;
import com.test.restful.dto.uitl.SearchReq;
import com.test.restful.entity.Author;
import com.test.restful.service.book.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class BookControllerUnitTest {

    @InjectMocks
    private BookController bookController;

    @Mock
    private BookService bookService;

    private Author author;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        author = new Author(
                1L,
                "SooHyoung",
                "Han",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    @Test
    void create() {
        BookCreateReq req = new BookCreateReq(
                "3วิธีรอด",
                "Three Way To Survive",
                "tls123",
                1L

        );
        BookCreateRes res = new BookCreateRes(
                1L,
                "3วิธีรอด",
                "Three Way To Survive",
                "tls123",
                author
        );
        when(bookService.create(req)).thenReturn(res);

        ResponseEntity<BookCreateRes> response = bookController.create(req);

        assertEquals(res, response.getBody());
        verify(bookService, times(1)).create(req);
    }

    @Test
    void findAll() {
        SearchReq req = new SearchReq();
        req.setKeyword("Three");
        req.setPage(0);
        req.setSize(10);

        List<BookSearchRes> exiting = List.of(
                new BookSearchRes(
                        1L,
                        "เล่ม 1",
                        "Three 1",
                        "book 1"
                ),
                new BookSearchRes(
                        2L,
                        "เล่ม 2",
                        "Three 2",
                        "book 2"
                )
        );

        Page<BookSearchRes> pageRes = new PageImpl<>(exiting);
        when(bookService.list("Three", 0, 10)).thenReturn(pageRes);

        ResponseEntity<Page<BookSearchRes>> response = bookController.findAll(req);

        assertEquals(pageRes, response.getBody());
        verify(bookService, times(1)).list("Three", 0, 10);
    }

    @Test
    void findById() {
        Long id = 1L;
        BookViewRes res = new BookViewRes(
                1L,
                "3วิธีรอด",
                "Three Way To Survive",
                "tls123",
                author
        );
        when(bookService.findById(id)).thenReturn(res);

        ResponseEntity<BookViewRes> response = bookController.findById(id);

        assertEquals(res, response.getBody());
        verify(bookService, times(1)).findById(id);
    }

    @Test
    void update() {
        Long id = 1L;
        BookCreateReq req = new BookCreateReq(
                "สาม",
                "Three",
                "tls123",
                1L

        );
        BookCreateRes res = new BookCreateRes(
                1L,
                "สาม",
                "Three",
                "tls123",
                author
        );
        when(bookService.update(id, req)).thenReturn(res);

        ResponseEntity<BookCreateRes> response = bookController.update(id, req);

        assertEquals(res, response.getBody());
        verify(bookService, times(1)).update(id, req);
    }

    @Test
    void deleteById() {
        Long id = 1L;

        doNothing().when(bookService).deleteById(id);

        bookController.deleteById(id);

        verify(bookService, times(1)).deleteById(id);
    }
}