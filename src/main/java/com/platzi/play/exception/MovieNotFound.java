package com.platzi.play.exception;

public class MovieNotFound extends RuntimeException{
    public MovieNotFound(Long id){
        super("La película con el id: " + id + " no existe");
    }
}
