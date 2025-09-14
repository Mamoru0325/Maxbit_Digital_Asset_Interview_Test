package com.test.restful.specification.book;

import com.test.restful.entity.Book;
import org.springframework.data.jpa.domain.Specification;


public class BookSearchSpecification {
    public static Specification<Book> hasNameTh(String nameTh) {
        return (root, query, builder) ->
                builder.like(root.get("nameTh"), "%" + nameTh + "%");
    }

    public static Specification<Book> hasNameEng(String nameEng) {
        return (root, query, builder) ->
                builder.like(root.get("nameEng"), "%" + nameEng + "%");
    }

    public static Specification<Book> hasCode(String code) {
        return (root, query, builder) ->
                builder.like(root.get("code"), "%" + code + "%");
    }

    public static Specification<Book> hasAuthorFirstName(String firstName) {
        return (root, query, builder) ->
                builder.like(root.get("author").get("firstName"), "%" + firstName + "%");
    }

    public static Specification<Book> hasAuthorLastName(String lastName) {
        return (root, query, builder) ->
                builder.like(root.get("author").get("lastName"), "%" + lastName + "%");
    }

    public static Specification<Book> hasAuthorAlias(String alias) {
        return (root, query, builder) ->
                builder.like(root.get("author").get("alias"), "%" + alias + "%");
    }

    public static Specification<Book> nullDeletedAt() {
        return (root, query, builder) ->
                builder.isNull(root.get("deletedAt"));
    }
    public static Specification<Book> hasId(Long id) {
        return (root, query, builder) ->
                builder.equal(root.get("id"), id);
    }
}
