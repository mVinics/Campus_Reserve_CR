package com.tds_proj_final.proj.exception;

public class ReservaNaoPertenceAoUsuarioException extends RuntimeException {

    public ReservaNaoPertenceAoUsuarioException() {
        super("O usuário autenticado não possui permissão para alterar esta reserva.");
    }
}