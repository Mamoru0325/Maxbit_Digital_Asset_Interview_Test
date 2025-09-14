package com.test.restful.author;

import com.test.restful.dto.author.req.AuthorCreateReq;
import com.test.restful.dto.author.res.AuthorCreateRes;
import com.test.restful.dto.author.res.AuthorSearchRes;
import com.test.restful.entity.Author;
import com.test.restful.repository.AuthorRepository;
import com.test.restful.service.author.AuthorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureTestDatabase
@Transactional
public class AuthorServiceIntegrationTest {
    @Autowired
    private AuthorService authorService;

    @Autowired
    private AuthorRepository authorRepository;

    @BeforeEach
    void setUp() {
        authorRepository.deleteAll();
    }

    @Test
    void create() {
        AuthorCreateReq req = new AuthorCreateReq("Soo Hyoung", "Han", "tls123");
        AuthorCreateRes res = authorService.create(req);

        assertNotNull(res.getId());
        assertEquals("Soo Hyoung", res.getFirstName());
        assertEquals("Han", res.getLastName());
        assertEquals("tls123", res.getAlias());

        Optional<Author> authorOpt = authorRepository.findById(res.getId());
        assertTrue(authorOpt.isPresent());
    }

    @Test
    void list() {
        authorRepository.save(
                new Author(
                        null,
                        "Soo Hyoung",
                        "Han",
                        "tls123",
                        LocalDateTime.now(),
                        LocalDateTime.now()
                )
        );
        authorRepository.save(
                new Author(
                        null,
                        "Dokebi",
                        "King",
                        "Fourth Wall",
                        LocalDateTime.now(),
                        LocalDateTime.now()
                )
        );

        Page<AuthorSearchRes> result = authorService.list(null, 0, 10);

        assertEquals(2, result.getContent().size());
    }

    @Test
    void update() {
        Author saved = authorRepository.save(
                new Author(
                        null,
                        "Soo Hyoung",
                        "Han",
                        "tls123",
                        LocalDateTime.now(),
                        LocalDateTime.now())
        );

        AuthorCreateReq req = new AuthorCreateReq("Han", "Soo Hyoung", "tls123");
        AuthorCreateRes res = authorService.update(saved.getId(), req);

        assertEquals("Han", res.getFirstName());
        assertEquals("Soo Hyoung", res.getLastName());
        assertEquals("tls123", res.getAlias());
    }

    @Test
    void delete() {
        Author saved = authorRepository.save(
                new Author(
                        null,
                        "Soo Hyoung",
                        "Han",
                        "tls123",
                        LocalDateTime.now(),
                        LocalDateTime.now())
        );

        authorService.delete(saved.getId());

        Author deleted = authorRepository.findById(saved.getId()).orElseThrow();
        assertNotNull(deleted.getDeletedAt());
    }
}
