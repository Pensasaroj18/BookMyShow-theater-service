package com.alpha.theaterservice.exception;

public class DeletionNotAllowedException extends RuntimeException {
    public DeletionNotAllowedException(String message) { super(message); }
}