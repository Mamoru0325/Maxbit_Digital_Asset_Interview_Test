package com.test.restful.dto.book.res;

import com.test.restful.entity.Author;
import lombok.Getter;

public class BookSearchRes {
    private Long id;
    private String nameTh;
    private String nameEng;
    private String code;

    public BookSearchRes() {
    }

    public BookSearchRes(
            Long id,
            String nameTh,
            String nameEng,
            String code
    ) {
        this.id = id;
        this.nameTh = nameTh;
        this.nameEng = nameEng;
        this.code = code;
    }

    public Long getId() {
        return id;
    }

    public String getNameTh() {
        return nameTh;
    }

    public String getNameEng() {
        return nameEng;
    }

    public String getCode() {
        return code;
    }
}
