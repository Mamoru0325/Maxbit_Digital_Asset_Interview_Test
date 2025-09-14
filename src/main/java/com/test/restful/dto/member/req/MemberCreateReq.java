package com.test.restful.dto.member.req;

import jakarta.validation.constraints.*;

public class MemberCreateReq {
    @NotEmpty
    @NotNull
    @NotBlank
    private String firstName;

    @NotBlank
    @NotEmpty
    @NotNull
    private String lastName;

    @Email
    @NotBlank
    @NotEmpty
    @NotNull
    private String email;

    @Pattern(regexp="^0\\d{9}$")
    @NotNull
    @NotEmpty
    @NotBlank
    private String tel;

    public MemberCreateReq() {
    }

    public MemberCreateReq(
            String firstName,
            String lastName,
            String email,
            String tel
    ) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.tel = tel;
    }

    public @NotEmpty @NotNull @NotBlank String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotEmpty @NotNull @NotBlank String firstName) {
        this.firstName = firstName;
    }

    public @NotBlank @NotEmpty @NotNull String getLastName() {
        return lastName;
    }

    public void setLastName(@NotBlank @NotEmpty @NotNull String lastName) {
        this.lastName = lastName;
    }

    public @Email @NotBlank @NotEmpty @NotNull String getEmail() {
        return email;
    }

    public void setEmail(@Email @NotBlank @NotEmpty @NotNull String email) {
        this.email = email;
    }

    public @Pattern(regexp = "^0\\d{9}$") @NotNull @NotEmpty @NotBlank String getTel() {
        return tel;
    }

    public void setTel(@Pattern(regexp = "^0\\d{9}$") @NotNull @NotEmpty @NotBlank String tel) {
        this.tel = tel;
    }
}
