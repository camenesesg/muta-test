package com.muta.test.common;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) { super(message); }
}