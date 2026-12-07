package com.tds_proj_final.proj.dto.response;

public record RecursoResponse(
        Long id,
        String nome,
        String descricao,
        Integer quantidade,
        Long salaId,
        String salaNome
) {
}