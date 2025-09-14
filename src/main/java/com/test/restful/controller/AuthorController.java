package com.test.restful.controller;

import com.test.restful.dto.author.req.AuthorCreateReq;
import com.test.restful.dto.author.res.AuthorCreateRes;
import com.test.restful.dto.author.res.AuthorSearchRes;
import com.test.restful.dto.author.res.AuthorViewRes;
import com.test.restful.dto.uitl.SearchReq;
import com.test.restful.service.author.AuthorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/authors")
public class AuthorController {
    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @PostMapping("/")
    public ResponseEntity<AuthorCreateRes> create(@RequestBody @Valid AuthorCreateReq author) {
        return ResponseEntity.ok(authorService.create(author));
    }

    @GetMapping("/")
    public ResponseEntity<Page<AuthorSearchRes>> list(
            @ModelAttribute SearchReq req
            ) {
        return ResponseEntity.ok(authorService.list(
                req.getKeyword(),
                req.getPage(),
                req.getSize()
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorViewRes> findById(@PathVariable Long id) {
        return ResponseEntity.ok(authorService.view(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AuthorCreateRes> update(
            @PathVariable  Long id,
            @RequestBody @Valid AuthorCreateReq author
    ) {
        return ResponseEntity.ok(authorService.update(id, author));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable  Long id) {
        authorService.delete(id);
    }
}
