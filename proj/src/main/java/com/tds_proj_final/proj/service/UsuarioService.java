package com.tds_proj_final.proj.service;

import com.tds_proj_final.proj.dto.request.CriarUsuarioRequest;
import com.tds_proj_final.proj.dto.response.UsuarioResponse;
import com.tds_proj_final.proj.exception.EmailJaCadastradoException;
import com.tds_proj_final.proj.model.Usuario;
import com.tds_proj_final.proj.model.UsuarioPerfil;
import com.tds_proj_final.proj.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioResponse cadastrar(
            CriarUsuarioRequest request
    ) {
        String emailNormalizado = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (
                usuarioRepository.existsByEmailIgnoreCase(
                        emailNormalizado
                )
        ) {
            throw new EmailJaCadastradoException(
                    emailNormalizado
            );
        }

        Usuario usuario = new Usuario();

        usuario.setNome(request.nome().trim());
        usuario.setEmail(emailNormalizado);
        usuario.setPerfil(UsuarioPerfil.ALUNO);
        usuario.setAtivo(true);
        usuario.setSenha(
                passwordEncoder.encode(request.senha())
        );
        Usuario usuarioSalvo =
                usuarioRepository.save(usuario);

        return converterParaResponse(usuarioSalvo);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listarTodos() {
        return usuarioRepository
                .findAll(
                        Sort.by("nome").ascending()
                )
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    @Transactional
    public void excluir(
            Long id,
            String emailAdministrador
    ) {

        Usuario usuario = usuarioRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Usuário não encontrado."
                        )
                );

        if (
                usuario.getEmail()
                        .equalsIgnoreCase(emailAdministrador)
        ) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O administrador não pode desativar a própria conta."
            );
        }

        if (!usuario.isAtivo()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A conta já está desativada."
            );
        }

        usuario.setAtivo(false);
    }

    private UsuarioResponse converterParaResponse(
            Usuario usuario
    ) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getPerfil(),
                usuario.isAtivo()
        );
    }
}