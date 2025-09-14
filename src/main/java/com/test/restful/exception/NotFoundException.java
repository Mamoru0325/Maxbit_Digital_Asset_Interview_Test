package com.test.restful.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String resource, Object id) {
        super(resource + " not found with id: " + id);
    }
    public NotFoundException(String resource, String id) {
        super(resource + " not found with keyword: " + id);
    }
}
