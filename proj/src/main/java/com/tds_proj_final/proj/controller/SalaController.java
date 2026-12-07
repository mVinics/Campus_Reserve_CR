package com.tds_proj_final.proj.controller;

import com.tds_proj_final.proj.dto.request.AtualizarSalaRequest;
import com.tds_proj_final.proj.dto.request.CriarSalaRequest;
import com.tds_proj_final.proj.dto.response.SalaResponse;
import com.tds_proj_final.proj.service.SalaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salas")
@RequiredArgsConstructor
public class SalaController {

    private final SalaService salaService;

    @PostMapping
    public ResponseEntity<SalaResponse> cadastrar(
            @Valid @RequestBody CriarSalaRequest request
    ) {
        SalaResponse sala = salaService.cadastrar(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(sala);
    }

    @GetMapping
    public ResponseEntity<List<SalaResponse>> listarTodas() {
        return ResponseEntity.ok(
                salaService.listarTodas()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalaResponse> buscarPorId(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                salaService.buscarPorId(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalaResponse> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody AtualizarSalaRequest request
    ) {
        return ResponseEntity.ok(
                salaService.atualizar(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id
    ) {
        salaService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}