package com.test.restful.book;

import com.test.restful.dto.book.req.BookCreateReq;
import com.test.restful.dto.book.res.BookCreateRes;
import com.test.restful.dto.book.res.BookSearchRes;
import com.test.restful.dto.book.res.BookViewRes;
import com.test.restful.entity.Author;
import com.test.restful.entity.Book;
import com.test.restful.repository.AuthorRepository;
import com.test.restful.repository.BookRepository;
import com.test.restful.service.book.BookService;
import com.test.restful.service.author.AuthorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class BookServiceIntegrationTest {

    @Autowired
    private BookService bookService;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private AuthorService authorService;

    private Author savedAuthor;

    @BeforeEach
    void setUp() {
        Author author = new Author(
                "SooHyoung",
                "Han",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        savedAuthor = authorRepository.save(author);
    }

    @Test
    void create() {
        BookCreateReq req = new BookCreateReq(
                "สามวิธีเอาชีวิตรอดในวันที่โลกล่มสลาย",
                "Three Ways to Survive in The Apocalypse",
                "tls123",
                1L
        );

        BookCreateRes res = bookService.create(req);

        assertNotNull(res.getId());
        assertEquals("สามวิธีเอาชีวิตรอดในวันที่โลกล่มสลาย", res.getNameTh());
        assertEquals("Three Ways to Survive in The Apocalypse", res.getNameEng());
        assertEquals("tls123", res.getCode());
        assertEquals(savedAuthor.getId(), res.getAuthor().getId());
    }

    @Test
    void findById() {
        Book book = new Book(
                "โลกหลังวันล่มสลาย",
                "The World After The Fall",
                "song001",
                LocalDateTime.now(),
                LocalDateTime.now(),
                savedAuthor);
        book = bookRepository.save(book);

        BookViewRes res = bookService.findById(book.getId());
        assertEquals(book.getId(), res.getId());
        assertEquals("โลกหลังวันล่มสลาย", res.getNameTh());
    }

    @Test
    void list() {
        bookRepository.save(
                new Book(
                    "Thai Book 1",
                    "Eng 1",
                    "B101",
                    LocalDateTime.now(),
                    LocalDateTime.now(),
                    savedAuthor
                )
        );
        bookRepository.save(
                new Book(
                        "Thai Book 2",
                        "Eng 2",
                        "B102",
                        LocalDateTime.now(),
                        LocalDateTime.now(),
                        savedAuthor
                )
        );

        List<BookSearchRes> books = bookService.list("Thai", 0, 10).getContent();
        assertEquals(2, books.size());
    }

    @Test
    void update() {
        Book book = new Book(
                "สามวิธีเอาชีวิตรอดในวันที่โลกล่มสลาย",
                "Three Ways to Survive in The Apocalypse",
                "tls123",
                LocalDateTime.now(),
                LocalDateTime.now(),
                savedAuthor
        );
        book = bookRepository.save(book);

        BookCreateReq updateReq = new BookCreateReq(
                "สามวิธีเอาชีวิตรอดในวันที่โลกล่มสลาย",
                "Three Ways to Survive in The Apocalypse",
                "tls123",
                savedAuthor.getId()
        );

        BookCreateRes res = bookService.update(book.getId(), updateReq);
        assertEquals("สามวิธีเอาชีวิตรอดในวันที่โลกล่มสลาย", res.getNameTh());
        assertEquals("Three Ways to Survive in The Apocalypse", res.getNameEng());
        assertEquals("tls123", res.getCode());
    }

    @Test
    void deleteById() {
        Book book = new Book(
                "To Delete",
                "To Delete",
                "B300",
                LocalDateTime.now(),
                LocalDateTime.now(),
                savedAuthor);
        book = bookRepository.save(book);

        bookService.deleteById(book.getId());
        Book deletedBook = bookRepository.findById(book.getId()).orElse(null);
        assertNotNull(deletedBook.getDeletedAt());
    }
}