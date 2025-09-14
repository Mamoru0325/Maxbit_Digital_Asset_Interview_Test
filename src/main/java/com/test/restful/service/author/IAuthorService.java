package com.test.restful.service.author;

import com.test.restful.dto.author.req.AuthorCreateReq;
import com.test.restful.dto.author.res.AuthorCreateRes;
import com.test.restful.dto.author.res.AuthorSearchRes;
import com.test.restful.dto.author.res.AuthorViewRes;
import com.test.restful.entity.Author;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IAuthorService {
    AuthorCreateRes create(AuthorCreateReq author);
    Page<AuthorSearchRes> list(String req, int page, int size);
    AuthorViewRes view(Long id);
    Author findById (Long id);
    AuthorCreateRes update(Long id, AuthorCreateReq author);
    void delete(Long id);
}
