package com.alpha.theaterservice.exception;

public class InvalidShowStatusException extends RuntimeException {
    public InvalidShowStatusException(String message) { super(message); }
}