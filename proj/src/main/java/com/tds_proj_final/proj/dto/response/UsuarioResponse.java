package com.tds_proj_final.proj.dto.response;

import com.tds_proj_final.proj.model.UsuarioPerfil;

public record UsuarioResponse(
        Long id,
        String nome,
        String email,
        UsuarioPerfil perfil,
        boolean ativo
) {
}