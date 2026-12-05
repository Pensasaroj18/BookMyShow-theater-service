package com.alpha.theaterservice.exception;

public class InvalidShowDateException extends RuntimeException {
    public InvalidShowDateException(String message) { super(message); }
}