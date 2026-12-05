
package com.alpha.theaterservice.exception;

public class TheaterAlreadyExistWithContactException extends RuntimeException {

    public TheaterAlreadyExistWithContactException() {
        super("Theater Already Exists With This Contact Number");
    }
}
