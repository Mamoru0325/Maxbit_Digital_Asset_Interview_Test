package com.test.restful.dto.member.res;

import java.util.List;

public class MemberViewRes {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String tel;

    public MemberViewRes() {
    }

    public MemberViewRes(
            Long id,
            String firstName,
            String lastName,
            String email,
            String tel
    ) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.tel = tel;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }
}
