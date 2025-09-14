package com.test.restful.service.book;

import com.test.restful.dto.book.req.BookCreateReq;
import com.test.restful.dto.book.res.BookCreateRes;
import com.test.restful.dto.book.res.BookSearchRes;
import com.test.restful.dto.book.res.BookViewRes;
import com.test.restful.entity.Author;
import com.test.restful.entity.Book;
import com.test.restful.exception.NotFoundException;
import com.test.restful.repository.BookRepository;
import com.test.restful.service.author.AuthorService;
import com.test.restful.specification.book.BookSearchSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookService implements IBookService{
    private final BookRepository bookRepository;
    private final AuthorService authorService;

    public BookService(BookRepository bookRepository, AuthorService authorService) {
        this.bookRepository = bookRepository;
        this.authorService = authorService;
    }

    @Override
    public BookCreateRes create(BookCreateReq newBook) {
        Author author = authorService.findById(newBook.getAuthorId());
        Book book = new Book(
                newBook.getNameTh(),
                newBook.getNameEng(),
                newBook.getCode(),
                LocalDateTime.now(),
                LocalDateTime.now(),
                author
        );
        book = bookRepository.save(book);
        return new BookCreateRes(
                book.getId(),
                book.getNameTh(),
                book.getNameEng(),
                book.getCode(),
                book.getAuthor()
        );
    }

    @Override
    public Page<BookSearchRes> list(String kw, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id"));
        Specification<Book> spec = BookSearchSpecification.nullDeletedAt();
        if(kw != null && !kw.isBlank()) {
            Specification<Book> searchSpec = Specification.anyOf(
                    BookSearchSpecification.hasNameTh(kw),
                    BookSearchSpecification.hasNameEng(kw),
                    BookSearchSpecification.hasCode(kw),
                    BookSearchSpecification.hasAuthorFirstName(kw),
                    BookSearchSpecification.hasAuthorLastName(kw),
                    BookSearchSpecification.hasAuthorAlias(kw)
            );
            spec = spec.and(searchSpec);
        }
        return bookRepository
                .findAll(spec, pageable)
                .map(
                        query -> new BookSearchRes(
                                query.getId(),
                                query.getNameTh(),
                                query.getNameEng(),
                                query.getCode()
                        )
                );
    }

    @Override
    public BookViewRes findById(Long id) {
        Specification<Book> spec = Specification.allOf(
                BookSearchSpecification.hasId(id),
                BookSearchSpecification.nullDeletedAt()
        );
        Book book = bookRepository
                .findOne(spec)
                .orElseThrow(() -> new NotFoundException("Book", id));
        return new BookViewRes(
                book.getId(),
                book.getNameTh(),
                book.getNameEng(),
                book.getCode(),
                book.getAuthor()
        );
    }

    @Override
    public BookCreateRes update(Long id, BookCreateReq newBook) {
        Specification<Book> spec = Specification.allOf(
                BookSearchSpecification.hasId(id),
                BookSearchSpecification.nullDeletedAt()
        );
        Book oldBook = bookRepository
                .findOne(spec)
                .orElseThrow(() -> new NotFoundException("Book", id));
        Author author = authorService.findById(newBook.getAuthorId());
        oldBook.setUpdatedAt(LocalDateTime.now());
        oldBook.setNameTh(newBook.getNameTh());
        oldBook.setNameEng(newBook.getNameEng());
        oldBook.setCode(newBook.getCode());
        oldBook.setAuthor(author);
        oldBook = bookRepository.save(oldBook);
        return new BookCreateRes(
                oldBook.getId(),
                oldBook.getNameTh(),
                oldBook.getNameEng(),
                oldBook.getCode(),
                oldBook.getAuthor()
        );
    }

    @Override
    public void deleteById(Long id) {
        Specification<Book> spec = Specification.allOf(
                BookSearchSpecification.hasId(id),
                BookSearchSpecification.nullDeletedAt()
        );
        Book book = bookRepository
                .findOne(spec)
                .orElseThrow(() -> new NotFoundException("Book", id));
        book.setDeletedAt(LocalDateTime.now());
    }

}
