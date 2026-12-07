package com.tds_proj_final.proj.exception;

public class ReservaInvalidaException extends RuntimeException {
    public ReservaInvalidaException(String mensagem) {
        super(mensagem);
    }
}