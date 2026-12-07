package com.tds_proj_final.proj.exception;

public class SalaNaoEncontradaException extends RuntimeException {

    public SalaNaoEncontradaException(Long id) {
        super("Sala não encontrada com o ID: " + id);
    }
}