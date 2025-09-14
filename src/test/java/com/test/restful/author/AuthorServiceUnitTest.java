package com.test.restful.author;

import com.test.restful.dto.author.req.AuthorCreateReq;
import com.test.restful.dto.author.res.AuthorCreateRes;
import com.test.restful.dto.author.res.AuthorSearchRes;
import com.test.restful.entity.Author;
import com.test.restful.repository.AuthorRepository;
import com.test.restful.service.author.AuthorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class AuthorServiceUnitTest {
    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void create() {
        AuthorCreateReq req = new AuthorCreateReq(
                "Soo Hyoung",
                "Han",
                "tls123"
        );

        Author savedAuthor = new Author(
                1L,
                "Soo Hyoung",
                "Han",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        when(authorRepository.save(any(Author.class))).thenReturn(savedAuthor);

        AuthorCreateRes result = authorService.create(req);

        assertEquals(1L, result.getId());
        assertEquals("Soo Hyoung", result.getFirstName());
        assertEquals("Han", result.getLastName());
        assertEquals("tls123", result.getAlias());

        verify(authorRepository, times(1)).save(any(Author.class));
    }

    @Test
    void findById() {
        Author authorMock = new Author(
                1L,
                "Soo Hyoung",
                "Han",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        when(authorRepository.findOne(any(Specification.class)))
                .thenReturn(Optional.of(authorMock));

        Author result = authorService.findById(1L);

        assertEquals("Soo Hyoung", result.getFirstName());
        assertEquals("Han", result.getLastName());
        assertEquals("tls123", result.getAlias());

        verify(authorRepository, times(1)).findOne(any(Specification.class));
    }

    @Test
    void findAll() {
        List<Author> authors = List.of(
                new Author(
                        1L,
                        "Soo Hyoung",
                        "Han",
                        "tls123",
                        LocalDateTime.now(),
                        LocalDateTime.now()
                ),
                new Author(
                        2L,
                        "Dokebi",
                        "King",
                        "fourth Wall",
                        LocalDateTime.now(),
                        LocalDateTime.now()
                )
        );
        Page<Author> pageAuthors = new PageImpl<>(authors);

        when(authorRepository.findAll(any(Specification.class), any(Pageable.class)))
                .thenReturn(pageAuthors);

        Page<AuthorSearchRes> result = authorService.list(null, 0, 20);
        assertEquals(2, result.getContent().size());
        verify(authorRepository, times(1)).findAll(any(Specification.class), any(Pageable.class));
    }

    @Test
    void update() {
        Long authorId = 1L;

        Author existing = new Author(
                authorId,
                "Soo Hyoung",
                "Han",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        when(authorRepository.findOne(any(Specification.class)))
                .thenReturn(Optional.of(existing));

        AuthorCreateReq req = new AuthorCreateReq(
                "Han",
                "Soo Hyoung",
                "tls123"
        );

        Author updated = new Author(
                authorId,
                "Han",
                "Soo Hyoung",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        when(authorRepository.save(any(Author.class))).thenReturn(updated);

        AuthorCreateRes result = authorService.update(authorId, req);

        assertEquals(authorId, result.getId());
        assertEquals("Han", result.getFirstName());
        assertEquals("Soo Hyoung", result.getLastName());
        assertEquals("tls123", result.getAlias());

        verify(authorRepository, times(1)).findOne(any(Specification.class));
        verify(authorRepository, times(1)).save(any(Author.class));
    }

    @Test
    void delete() {
        Long authorId = 1L;

        Author existing = new Author(
                authorId,
                "Soo Hyoung",
                "Han",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()

        );

        when(authorRepository.findOne(any(Specification.class)))
                .thenReturn(Optional.of(existing));

        when(authorRepository.save(any(Author.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        authorService.delete(authorId);

        verify(authorRepository, times(1)).findOne(any(Specification.class));

        verify(authorRepository, times(1)).save(any(Author.class));

        assertNotNull(existing.getDeletedAt());
    }
}
