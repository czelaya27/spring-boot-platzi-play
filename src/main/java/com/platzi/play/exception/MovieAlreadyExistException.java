package com.platzi.play.exception;

public class MovieAlreadyExistException extends RuntimeException {
    public MovieAlreadyExistException(String message) {
        super("La película " + message + " ya existe");
    }
}
