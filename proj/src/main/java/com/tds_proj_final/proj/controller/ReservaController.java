package com.tds_proj_final.proj.controller;

import com.tds_proj_final.proj.dto.request.CriarReservaRequest;
import com.tds_proj_final.proj.dto.response.ReservaResponse;
import com.tds_proj_final.proj.service.ReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservas")
@RequiredArgsConstructor
public class ReservaController {

    private final ReservaService reservaService;

    @PostMapping
    public ResponseEntity<ReservaResponse> cadastrar(
            @Valid @RequestBody CriarReservaRequest request,
            Authentication authentication
    ) {
        ReservaResponse reserva = reservaService.cadastrar(
                request,
                authentication.getName()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(reserva);
    }

    @GetMapping
    public ResponseEntity<List<ReservaResponse>> listarTodas() {
        return ResponseEntity.ok(
                reservaService.listarTodas()
        );
    }

    @GetMapping("/minhas")
    public ResponseEntity<List<ReservaResponse>> listarMinhasReservas(
            Authentication authentication
    ) {
        List<ReservaResponse> reservas =
                reservaService.listarMinhasReservas(
                        authentication.getName()
                );

        return ResponseEntity.ok(reservas);
    }

    //endpoint cancelar
    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<ReservaResponse> cancelar(
            @PathVariable Long id,
            Authentication authentication
    ) {
        ReservaResponse reserva = reservaService.cancelar(
                id,
                authentication.getName()
        );

        return ResponseEntity.ok(reserva);
    }

    //endpoint aprovado/rejeitado
    @PatchMapping("/{id}/aprovar")
    public ResponseEntity<ReservaResponse> aprovar(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                reservaService.aprovar(id)
        );
    }

    @PatchMapping("/{id}/rejeitar")
    public ResponseEntity<ReservaResponse> rejeitar(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                reservaService.rejeitar(id)
        );
    }

    //reserva por ID
    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponse> buscarPorId(
            @PathVariable Long id,
            Authentication authentication
    ) {
        boolean administrador = authentication
                .getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch("ROLE_ADMIN"::equals);

        ReservaResponse reserva =
                reservaService.buscarPorId(
                        id,
                        authentication.getName(),
                        administrador
                );

        return ResponseEntity.ok(reserva);
    }

}