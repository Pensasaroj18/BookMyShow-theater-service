
package com.alpha.theaterservice.exception;

public class TheaterNotFoundException extends RuntimeException {

    public TheaterNotFoundException() {
        super("Theater Not Found");
    }
}
