package com.test.restful.book;

import com.test.restful.dto.book.req.BookCreateReq;
import com.test.restful.dto.book.res.BookCreateRes;
import com.test.restful.dto.book.res.BookViewRes;
import com.test.restful.entity.Author;
import com.test.restful.entity.Book;
import com.test.restful.exception.NotFoundException;
import com.test.restful.repository.BookRepository;
import com.test.restful.service.author.AuthorService;
import com.test.restful.service.book.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class BookServiceUnitTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorService authorService;

    @InjectMocks
    private BookService bookService;

    private Author author;
    private Book book;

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

        book = new Book(
                1L,
                "สามวิธีเอาชีวิตรอดในวันที่โลกล่มสลาย",
                "Three Ways to Survive in The Apocalypse",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now(),
                author
        );
    }

    @Test
    void create_ShouldReturnCreatedBook() {
        BookCreateReq req = new BookCreateReq(
                "สามวิธีเอาชีวิตรอดในวันที่โลกล่มสลาย",
                "Three Ways to Survive in The Apocalypse",
                "tls123",
                1L
        );

        when(authorService.findById(1L)).thenReturn(author);
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        BookCreateRes result = bookService.create(req);

        assertThat(result.getId()).isEqualTo(book.getId());
        assertThat(result.getNameTh()).isEqualTo("สามวิธีเอาชีวิตรอดในวันที่โลกล่มสลาย");
        assertThat(result.getNameEng()).isEqualTo("Three Ways to Survive in The Apocalypse");
        assertThat(result.getAuthor()).isEqualTo(author);

        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    void findById_ShouldReturnBookView() {
        when(bookRepository.findOne(any(Specification.class))).thenReturn(Optional.of(book));

        BookViewRes result = bookService.findById(1L);

        assertThat(result.getId()).isEqualTo(book.getId());
        assertThat(result.getNameTh()).isEqualTo(book.getNameTh());
    }

    @Test
    void findById_ShouldThrowNotFound() {
        when(bookRepository.findOne(any(Specification.class))).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> bookService.findById(1L));
    }

    @Test
    void update_ShouldReturnUpdatedBook() {
        BookCreateReq req = new BookCreateReq(
                "3วิธีรอด",
                "Three way to survive",
                "TLS123",
                1L
        );

        when(bookRepository.findOne(any(Specification.class))).thenReturn(Optional.of(book));
        when(authorService.findById(1L)).thenReturn(author);
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        BookCreateRes result = bookService.update(1L, req);

        assertThat(result.getNameTh()).isEqualTo("3วิธีรอด");
        assertThat(result.getNameEng()).isEqualTo("Three way to survive");
        assertThat(result.getCode()).isEqualTo("TLS123");
    }

    @Test
    void deleteById_ShouldSetDeletedAt() {
        when(bookRepository.findOne(any(Specification.class))).thenReturn(Optional.of(book));

        bookService.deleteById(1L);

        assertThat(book.getDeletedAt()).isNotNull();
    }

    @Test
    void deleteById_ShouldThrowNotFound() {
        when(bookRepository.findOne(any(Specification.class))).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> bookService.deleteById(1L));
    }

    @Test
    void list_ShouldReturnPage() {
        Pageable pageable = PageRequest.of(0, 10, Sort.by("id"));
        Page<Book> page = new PageImpl<>(List.of(book), pageable, 1);

        when(bookRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(page);

        var result = bookService.list("", 0, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getId()).isEqualTo(book.getId());
    }
}
