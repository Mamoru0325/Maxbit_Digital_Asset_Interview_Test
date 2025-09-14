package com.test.restful.dto.uitl;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ErrorRes {
    private int status;
    private String error;
    private String message;
    private LocalDateTime timestamp;

    public ErrorRes(int status, String error, String message) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
}
