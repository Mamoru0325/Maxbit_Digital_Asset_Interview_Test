package com.test.restful.specification.member;

import com.test.restful.entity.Member;
import org.springframework.data.jpa.domain.Specification;

public class MemberSearchSpecification {
    public static Specification<Member> hasFirstName(String firstName) {
        return (root, query, builder) ->
                builder.like(root.get("firstName"), "%" + firstName + "%");
    }

    public static Specification<Member> hasLastName(String lastName) {
        return (root, query, builder) ->
                builder.like(root.get("lastName"), "%" + lastName + "%");
    }

    public static Specification<Member> hasEmail(String email) {
        return (root, query, builder) ->
                builder.like(root.get("email"), "%" + email + "%");
    }

    public static Specification<Member> hasTel(String tel) {
        return (root, query, builder) ->
                builder.like(root.get("tel"), "%" + tel + "%");
    }

    public static Specification<Member> nullDeletedAt() {
        return (root, query, builder) ->
                builder.isNull(root.get("deletedAt"));
    }

    public static Specification<Member> hasId(Long id) {
        return (root, query, builder) ->
                builder.equal(root.get("id"), id);
    }
}
