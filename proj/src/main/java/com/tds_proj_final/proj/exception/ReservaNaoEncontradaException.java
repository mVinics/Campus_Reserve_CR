package com.tds_proj_final.proj.exception;

public class ReservaNaoEncontradaException extends RuntimeException {
    public ReservaNaoEncontradaException(Long id) {
        super("Reserva não encontrada com o ID: " + id);
    }
}
