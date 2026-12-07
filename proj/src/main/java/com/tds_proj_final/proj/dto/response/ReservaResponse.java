package com.tds_proj_final.proj.dto.response;

import com.tds_proj_final.proj.model.ReservaStatus;

import java.time.LocalDateTime;

public record ReservaResponse(
        Long id,

        Long usuarioId,
        String usuarioNome,
        String usuarioEmail,

        Long salaId,
        String salaNome,

        LocalDateTime inicio,
        LocalDateTime fim,
        Integer quantidadeParticipantes,
        String justificativa,
        ReservaStatus status
) {
}