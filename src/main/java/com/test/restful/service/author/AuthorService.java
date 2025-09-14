package com.test.restful.service.author;

import com.test.restful.dto.author.req.AuthorCreateReq;
import com.test.restful.dto.author.res.AuthorCreateRes;
import com.test.restful.dto.author.res.AuthorSearchRes;
import com.test.restful.dto.author.res.AuthorViewRes;
import com.test.restful.entity.Author;
import com.test.restful.exception.NotFoundException;
import com.test.restful.repository.AuthorRepository;
import com.test.restful.specification.author.AuthorSearchSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthorService implements IAuthorService {
    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public AuthorCreateRes create(AuthorCreateReq newAuthor) {
        Author author = new Author(
                newAuthor.getFirstName(),
                newAuthor.getLastName(),
                newAuthor.getAlias(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        author = authorRepository.save(author);
        return new AuthorCreateRes(
                author.getId(),
                author.getFirstName(),
                author.getLastName(),
                author.getAlias()
        );
    }

    @Override
    public Page<AuthorSearchRes> list(String req, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id"));
        Specification<Author> spec = AuthorSearchSpecification.nullDeletedAt();
        if (req != null && !req.isBlank()) {
            Specification<Author> searchSpec = Specification.anyOf(
                    AuthorSearchSpecification.hasFirstName(req),
                    AuthorSearchSpecification.hasLastName(req),
                    AuthorSearchSpecification.hasAlias(req)
            );
            spec = spec.and(searchSpec);
        }
        return authorRepository
                .findAll(spec, pageable)
                .map(
                        query -> new AuthorSearchRes(
                                query.getId(),
                                query.getFirstName(),
                                query.getLastName(),
                                query.getAlias()
                        )
                );
    }

    @Override
    public AuthorViewRes view(Long id) {
        Specification<Author> spec = Specification.allOf(
                AuthorSearchSpecification.hasId(id),
                AuthorSearchSpecification.nullDeletedAt()
        );
        Author author = authorRepository
                .findOne(spec)
                .orElseThrow(() -> new NotFoundException("Author", id));

        return new AuthorViewRes(
                author.getId(),
                author.getFirstName(),
                author.getLastName(),
                author.getAlias(),
                author.getBooks()
        );
    }

    @Override
    public Author findById(Long id) {
        Specification<Author> spec = Specification.allOf(
                AuthorSearchSpecification.hasId(id),
                AuthorSearchSpecification.nullDeletedAt()
        );
        return authorRepository
                .findOne(spec)
                .orElseThrow(() -> new NotFoundException("Author", id));
    }

    @Override
    public AuthorCreateRes update(Long id, AuthorCreateReq author) {
        Specification<Author> spec = Specification.allOf(
                AuthorSearchSpecification.hasId(id),
                AuthorSearchSpecification.nullDeletedAt()
        );
        Author oldAuthor = authorRepository
                .findOne(spec)
                .orElseThrow(() -> new NotFoundException("Author", id));
        oldAuthor.setFirstName(author.getFirstName());
        oldAuthor.setAlias(author.getAlias());
        oldAuthor.setUpdatedAt(LocalDateTime.now());
        oldAuthor = authorRepository.save(oldAuthor);
        return new AuthorCreateRes(
                oldAuthor.getId(),
                oldAuthor.getFirstName(),
                oldAuthor.getLastName(),
                oldAuthor.getAlias()
        );
    }

    @Override
    public void delete(Long id) {
        Specification<Author> spec = Specification.allOf(
                AuthorSearchSpecification.hasId(id),
                AuthorSearchSpecification.nullDeletedAt()
        );
        Author old_author = authorRepository
                .findOne(spec)
                .orElseThrow(() -> new NotFoundException("Author", id));
        old_author.setUpdatedAt(LocalDateTime.now());
        old_author.setDeletedAt(LocalDateTime.now());
        authorRepository.save(old_author);
    }
}
