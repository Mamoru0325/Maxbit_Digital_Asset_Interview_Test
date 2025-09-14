package com.test.restful.dto.book.req;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class BookCreateReq {
    @NotNull
    @NotEmpty
    @Size(min = 1, max = 200)
    private String nameTh;

    @NotNull
    @NotEmpty
    @Size(min = 1, max = 200)
    private String nameEng;

    @NotNull
    @NotEmpty
    @Size(min = 1, max = 32)
    private String code;

    @NotNull
    private Long authorId;

    public BookCreateReq() {
    }

    public BookCreateReq(String nameTh, String nameEng, String code, Long authorId) {
        this.nameTh = nameTh;
        this.nameEng = nameEng;
        this.code = code;
        this.authorId = authorId;
    }

    public @NotNull @NotEmpty @Size(min = 1, max = 200) String getNameTh() {
        return nameTh;
    }

    public void setNameTh(@NotNull @NotEmpty @Size(min = 1, max = 200) String nameTh) {
        this.nameTh = nameTh;
    }

    public @NotNull @NotEmpty @Size(min = 1, max = 200) String getNameEng() {
        return nameEng;
    }

    public void setNameEng(@NotNull @NotEmpty @Size(min = 1, max = 200) String nameEng) {
        this.nameEng = nameEng;
    }

    public @NotNull @NotEmpty @Size(min = 1, max = 32) String getCode() {
        return code;
    }

    public void setCode(@NotNull @NotEmpty @Size(min = 1, max = 32) String code) {
        this.code = code;
    }

    public @NotNull Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(@NotNull Long authorId) {
        this.authorId = authorId;
    }
}
