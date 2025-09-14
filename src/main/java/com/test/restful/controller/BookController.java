package com.test.restful.controller;

import com.test.restful.dto.book.req.BookCreateReq;
import com.test.restful.dto.book.res.BookCreateRes;
import com.test.restful.dto.book.res.BookSearchRes;
import com.test.restful.dto.book.res.BookViewRes;
import com.test.restful.dto.uitl.SearchReq;
import com.test.restful.service.book.BookService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/")
    public ResponseEntity<BookCreateRes> create(@RequestBody @Valid BookCreateReq req) {
        return ResponseEntity.ok(bookService.create(req));
    }

    @GetMapping("/")
    public ResponseEntity<Page<BookSearchRes>> findAll(@ModelAttribute SearchReq req) {
        return ResponseEntity.ok(bookService.list(req.getKeyword(), req.getPage(), req.getSize()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookViewRes> findById(@PathVariable  Long id) {
        return ResponseEntity.ok(bookService.findById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BookCreateRes> update(
            @PathVariable  Long id,
            @RequestBody @Valid BookCreateReq body
    ) {
        return ResponseEntity.ok(bookService.update(id, body));
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable  Long id) {
        bookService.deleteById(id);
    }
}
