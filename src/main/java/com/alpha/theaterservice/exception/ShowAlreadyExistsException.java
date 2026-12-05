package com.alpha.theaterservice.exception;

public class ShowAlreadyExistsException extends RuntimeException {

    public ShowAlreadyExistsException() {
        super("Show Already Exists for this Screen, Date and Time");
    }
}