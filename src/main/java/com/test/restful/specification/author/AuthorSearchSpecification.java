package com.test.restful.specification.author;

import com.test.restful.entity.Author;
import org.springframework.data.jpa.domain.Specification;

public class AuthorSearchSpecification {
    public static Specification<Author> hasFirstName(String firstName) {
        return (root, query, builder) ->
                builder.like(root.get("firstName"), "%" + firstName + "%");
    }

    public static Specification<Author> hasLastName(String lastName) {
        return (root, query, builder) ->
                builder.like(root.get("lastName"), "%" + lastName + "%");
    }

    public static Specification<Author> hasAlias(String alias) {
        return (root, query, builder) ->
                builder.like(root.get("alias"), "%" + alias + "%");
    }

    public static Specification<Author> nullDeletedAt() {
        return (root, query, builder) ->
                builder.isNull(root.get("deletedAt"));
    }

    public static Specification<Author> hasId(Long id) {
        return (root, query, builder) ->
                builder.equal(root.get("id"), id);
    }
}
