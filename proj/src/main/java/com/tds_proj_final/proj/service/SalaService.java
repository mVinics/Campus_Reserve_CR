package com.tds_proj_final.proj.service;

import com.tds_proj_final.proj.dto.request.AtualizarSalaRequest;
import com.tds_proj_final.proj.dto.request.CriarSalaRequest;
import com.tds_proj_final.proj.dto.response.SalaResponse;
import com.tds_proj_final.proj.exception.SalaNaoEncontradaException;
import com.tds_proj_final.proj.model.Sala;
import com.tds_proj_final.proj.repository.SalaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalaService {

    private final SalaRepository salaRepository;

    @Transactional
    public SalaResponse cadastrar(CriarSalaRequest request) {

        Sala sala = new Sala();

        sala.setNome(request.nome().trim());
        sala.setDescricao(request.descricao());
        sala.setCapacidade(request.capacidade());
        sala.setTipo(request.tipo());
        sala.setStatus(request.status());

        Sala salaSalva = salaRepository.save(sala);

        return converterParaResponse(salaSalva);
    }

    @Transactional(readOnly = true)
    public List<SalaResponse> listarTodas() {
        return salaRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public SalaResponse buscarPorId(Long id) {
        return converterParaResponse(buscarSala(id));
    }

    @Transactional
    public SalaResponse atualizar(
            Long id,
            AtualizarSalaRequest request
    ) {

        Sala sala = buscarSala(id);

        sala.setNome(request.nome().trim());
        sala.setDescricao(request.descricao());
        sala.setCapacidade(request.capacidade());
        sala.setTipo(request.tipo());
        sala.setStatus(request.status());

        Sala salaAtualizada = salaRepository.save(sala);

        return converterParaResponse(salaAtualizada);
    }

    @Transactional
    public void excluir(Long id) {
        Sala sala = buscarSala(id);

        salaRepository.delete(sala);
    }

    private Sala buscarSala(Long id) {
        return salaRepository.findById(id)
                .orElseThrow(() ->
                        new SalaNaoEncontradaException(id)
                );
    }

    private SalaResponse converterParaResponse(Sala sala) {
        return new SalaResponse(
                sala.getId(),
                sala.getNome(),
                sala.getDescricao(),
                sala.getCapacidade(),
                sala.getTipo(),
                sala.getStatus()
        );
    }
}