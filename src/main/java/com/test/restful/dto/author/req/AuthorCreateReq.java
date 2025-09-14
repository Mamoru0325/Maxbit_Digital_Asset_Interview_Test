package com.test.restful.dto.author.req;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class AuthorCreateReq {
    @NotNull
    @NotEmpty
    @Size(min = 1, max = 50)
    private String firstName;

    @NotNull
    @NotEmpty
    @Size(min = 1, max = 50)
    private String lastName;

    @NotNull
    @NotEmpty
    @Size(min = 1, max = 50)
    private String alias;

    public AuthorCreateReq() {
    }

    public AuthorCreateReq(String firstName, String lastName, String alias) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.alias = alias;
    }

    public @NotNull @NotEmpty @Size(min = 1, max = 50) String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotNull @NotEmpty @Size(min = 1, max = 50) String firstName) {
        this.firstName = firstName;
    }

    public @NotNull @NotEmpty @Size(min = 1, max = 50) String getLastName() {
        return lastName;
    }

    public void setLastName(@NotNull @NotEmpty @Size(min = 1, max = 50) String lastName) {
        this.lastName = lastName;
    }

    public @NotNull @NotEmpty @Size(min = 1, max = 50) String getAlias() {
        return alias;
    }

    public void setAlias(@NotNull @NotEmpty @Size(min = 1, max = 50) String alias) {
        this.alias = alias;
    }
}
