package com.tds_proj_final.proj.controller;

import com.tds_proj_final.proj.dto.request.AtualizarRecursoRequest;
import com.tds_proj_final.proj.dto.request.CriarRecursoRequest;
import com.tds_proj_final.proj.dto.response.RecursoResponse;
import com.tds_proj_final.proj.service.RecursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recursos")
@RequiredArgsConstructor
public class RecursoController {

    private final RecursoService recursoService;

    @PostMapping
    public ResponseEntity<RecursoResponse> cadastrar(
            @Valid @RequestBody CriarRecursoRequest request
    ) {
        RecursoResponse recurso = recursoService.cadastrar(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(recurso);
    }

    @GetMapping
    public ResponseEntity<List<RecursoResponse>> listarTodos() {
        return ResponseEntity.ok(
                recursoService.listarTodos()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecursoResponse> buscarPorId(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                recursoService.buscarPorId(id)
        );
    }

    @GetMapping("/sala/{salaId}")
    public ResponseEntity<List<RecursoResponse>> listarPorSala(
            @PathVariable Long salaId
    ) {
        return ResponseEntity.ok(
                recursoService.listarPorSala(salaId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<RecursoResponse> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody AtualizarRecursoRequest request
    ) {
        return ResponseEntity.ok(
                recursoService.atualizar(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id
    ) {
        recursoService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}