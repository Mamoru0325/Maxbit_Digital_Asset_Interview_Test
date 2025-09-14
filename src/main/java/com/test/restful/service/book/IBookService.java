package com.test.restful.service.book;


import com.test.restful.dto.book.req.BookCreateReq;
import com.test.restful.dto.book.res.BookCreateRes;
import com.test.restful.dto.book.res.BookSearchRes;
import com.test.restful.dto.book.res.BookViewRes;
import com.test.restful.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IBookService {
    BookCreateRes create(BookCreateReq newBook);
    Page<BookSearchRes> list(String kw, int page, int size);
    BookViewRes findById(Long id);
    BookCreateRes update(Long id, BookCreateReq newBook);
    void deleteById(Long id);
}
