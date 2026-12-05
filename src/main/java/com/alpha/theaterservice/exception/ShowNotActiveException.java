package com.alpha.theaterservice.exception;

public class ShowNotActiveException extends RuntimeException {
    public ShowNotActiveException(String message) { super(message); }
}