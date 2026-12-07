package com.tds_proj_final.proj.dto.request;

import com.tds_proj_final.proj.model.SalaStatus;
import com.tds_proj_final.proj.model.SalaTipo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AtualizarSalaRequest(

        @NotBlank(message = "O nome é obrigatório")
        String nome,

        String descricao,

        @NotNull(message = "A capacidade é obrigatória")
        @Positive(message = "A capacidade deve ser maior que zero")
        Integer capacidade,

        @NotNull(message = "O tipo é obrigatório")
        SalaTipo tipo,

        @NotNull(message = "O status é obrigatório")
        SalaStatus status

) {
}