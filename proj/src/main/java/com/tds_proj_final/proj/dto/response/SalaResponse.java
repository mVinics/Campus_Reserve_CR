package com.tds_proj_final.proj.dto.response;

import com.tds_proj_final.proj.model.SalaStatus;
import com.tds_proj_final.proj.model.SalaTipo;

public record SalaResponse(
        Long id,
        String nome,
        String descricao,
        Integer capacidade,
        SalaTipo tipo,
        SalaStatus status
) {
}