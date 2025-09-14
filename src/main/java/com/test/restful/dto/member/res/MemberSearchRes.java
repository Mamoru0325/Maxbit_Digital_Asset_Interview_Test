package com.test.restful.dto.member.res;

public class MemberSearchRes {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String tel;

    public MemberSearchRes() {
    }

    public MemberSearchRes(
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

    public void setId(Long id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getTel() {
        return tel;
    }
}
