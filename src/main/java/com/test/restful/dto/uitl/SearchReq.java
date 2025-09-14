package com.test.restful.dto.uitl;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class SearchReq {
    @NotBlank
    private String keyword;
    @Min(0)
    private int page;
    @Min(10)
    private int size;

    public @NotBlank String getKeyword() {
        return keyword;
    }

    public void setKeyword(@NotBlank String keyword) {
        this.keyword = keyword;
    }

    @Min(0)
    public int getPage() {
        return page;
    }

    public void setPage(@Min(0) int page) {
        this.page = page;
    }

    @Min(10)
    public int getSize() {
        return size;
    }

    public void setSize(@Min(10) int size) {
        this.size = size;
    }
}
