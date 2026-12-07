package com.tds_proj_final.proj.exception;

public class RecursoNaoEncontradoException extends RuntimeException {
    public RecursoNaoEncontradoException(Long id) {
        super("Recurso não encontrado com o ID: " + id);
    }
}