package com.tds_proj_final.proj.service;

import com.tds_proj_final.proj.dto.request.AtualizarRecursoRequest;
import com.tds_proj_final.proj.dto.request.CriarRecursoRequest;
import com.tds_proj_final.proj.dto.response.RecursoResponse;
import com.tds_proj_final.proj.exception.RecursoNaoEncontradoException;
import com.tds_proj_final.proj.exception.SalaNaoEncontradaException;
import com.tds_proj_final.proj.model.Recurso;
import com.tds_proj_final.proj.model.Sala;
import com.tds_proj_final.proj.repository.RecursoRepository;
import com.tds_proj_final.proj.repository.SalaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecursoService {

    private final RecursoRepository recursoRepository;
    private final SalaRepository salaRepository;

    @Transactional
    public RecursoResponse cadastrar(CriarRecursoRequest request) {

        Sala sala = buscarSala(request.salaId());

        Recurso recurso = new Recurso();

        recurso.setNome(request.nome().trim());
        recurso.setDescricao(request.descricao());
        recurso.setQuantidade(request.quantidade());
        recurso.setSala(sala);

        Recurso recursoSalvo = recursoRepository.save(recurso);

        return converterParaResponse(recursoSalvo);
    }

    @Transactional(readOnly = true)
    public List<RecursoResponse> listarTodos() {
        return recursoRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<RecursoResponse> listarPorSala(Long salaId) {

        buscarSala(salaId);

        return recursoRepository.findBySalaId(salaId)
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public RecursoResponse buscarPorId(Long id) {
        Recurso recurso = recursoRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(id)
                );

        return converterParaResponse(recurso);
    }

    @Transactional
    public RecursoResponse atualizar(
            Long id,
            AtualizarRecursoRequest request
    ) {

        Recurso recurso = recursoRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(id)
                );

        Sala sala = buscarSala(request.salaId());

        recurso.setNome(request.nome().trim());
        recurso.setDescricao(request.descricao());
        recurso.setQuantidade(request.quantidade());
        recurso.setSala(sala);

        Recurso recursoAtualizado =
                recursoRepository.save(recurso);

        return converterParaResponse(recursoAtualizado);
    }

    @Transactional
    public void excluir(Long id) {
        Recurso recurso = recursoRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(id)
                );

        recursoRepository.delete(recurso);
    }

    private Sala buscarSala(Long salaId) {
        return salaRepository.findById(salaId)
                .orElseThrow(() ->
                        new SalaNaoEncontradaException(salaId)
                );
    }

    private RecursoResponse converterParaResponse(Recurso recurso) {
        return new RecursoResponse(
                recurso.getId(),
                recurso.getNome(),
                recurso.getDescricao(),
                recurso.getQuantidade(),
                recurso.getSala().getId(),
                recurso.getSala().getNome()
        );
    }
}