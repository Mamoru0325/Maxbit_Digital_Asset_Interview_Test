package com.test.restful.dto.author.res;

public class AuthorCreateRes {
    private Long id;
    private String firstName;
    private String lastName;
    private String alias;

    public AuthorCreateRes() {
    }

    public AuthorCreateRes(
            Long id, String
            firstName,
            String lastName,
            String alias
    ) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.alias = alias;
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
}
