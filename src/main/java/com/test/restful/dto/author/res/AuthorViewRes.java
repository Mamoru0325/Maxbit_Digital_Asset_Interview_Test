package com.test.restful.dto.author.res;

import com.test.restful.entity.Book;
import lombok.Data;

import java.util.List;

public class AuthorViewRes {
    private Long id;
    private String firstName;
    private String lastName;
    private String alias;
    private List<Book> books;

    public AuthorViewRes() {
    }

    public AuthorViewRes(Long id, String firstName, String lastName, String alias) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.alias = alias;
    }

    public AuthorViewRes(Long id, String firstName, String lastName, String alias, List<Book> books) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.alias = alias;
        this.books = books;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }
}
