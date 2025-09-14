package com.test.restful.dto.book.res;

import com.test.restful.entity.Author;

public class BookCreateRes {
    private Long id;
    private String nameTh;
    private String nameEng;
    private String code;
    private Author author;

    public BookCreateRes() {
    }

    public BookCreateRes(
            Long id,
            String nameTh,
            String nameEng,
            String code,
            Author author
    ) {
        this.id = id;
        this.nameTh = nameTh;
        this.nameEng = nameEng;
        this.code = code;
        this.author = author;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNameTh() {
        return nameTh;
    }

    public void setNameTh(String nameTh) {
        this.nameTh = nameTh;
    }

    public String getNameEng() {
        return nameEng;
    }

    public void setNameEng(String nameEng) {
        this.nameEng = nameEng;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }
}
