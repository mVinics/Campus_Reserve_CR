package com.tds_proj_final.proj.exception;

public class ReservaConflitoException extends RuntimeException {

    public ReservaConflitoException() {
        super("A sala já possui uma reserva nesse período.");
    }
}