package com.tds_proj_final.proj.service;

import com.tds_proj_final.proj.dto.request.CriarReservaRequest;
import com.tds_proj_final.proj.dto.response.ReservaResponse;
import com.tds_proj_final.proj.exception.*;
import com.tds_proj_final.proj.model.*;
import com.tds_proj_final.proj.repository.RecursoRepository;
import com.tds_proj_final.proj.repository.ReservaRepository;
import com.tds_proj_final.proj.repository.SalaRepository;
import com.tds_proj_final.proj.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ReservaService {

    private static final List<ReservaStatus> STATUS_QUE_BLOQUEIAM_HORARIO =
            List.of(
                    ReservaStatus.PENDENTE,
                    ReservaStatus.APROVADA
            );

    private final ReservaRepository reservaRepository;
    private final SalaRepository salaRepository;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public ReservaResponse cadastrar(
            CriarReservaRequest request,
            String emailUsuario
    ) {

        validarPeriodo(request);

        Usuario usuario = usuarioRepository
                .findByEmailIgnoreCase(emailUsuario)
                .orElseThrow(() ->
                        new UsuarioNaoEncontradoException(emailUsuario)
                );

        Sala sala = salaRepository
                .findById(request.salaId())
                .orElseThrow(() ->
                        new SalaNaoEncontradaException(request.salaId())
                );

        validarDisponibilidade(sala);
        validarCapacidade(
                sala,
                request.quantidadeParticipantes()
        );
        validarConflito(sala, request);

        Reserva reserva = new Reserva();

        reserva.setUsuario(usuario);
        reserva.setSala(sala);
        reserva.setInicio(request.inicio());
        reserva.setFim(request.fim());
        reserva.setQuantidadeParticipantes(
                request.quantidadeParticipantes()
        );
        reserva.setJustificativa(
                normalizarJustificativa(
                        request.justificativa()
                )
        );
        reserva.setStatus(ReservaStatus.PENDENTE);

        Reserva reservaSalva =
                reservaRepository.save(reserva);

        return converterParaResponse(reservaSalva);
    }

    private void validarPeriodo(CriarReservaRequest request) {
        if (!request.inicio().isBefore(request.fim())) {
            throw new ReservaInvalidaException(
                    "A data e hora de início devem ser anteriores ao fim."
            );
        }
    }

    private void validarDisponibilidade(Sala sala) {

        if (sala.getStatus() != SalaStatus.DISPONIVEL) {
            throw new ReservaInvalidaException(
                    "A sala não está disponível para reserva."
            );
        }
    }

    private void validarCapacidade(
            Sala sala,
            Integer quantidadeParticipantes
    ) {

        if (quantidadeParticipantes > sala.getCapacidade()) {
            throw new ReservaInvalidaException(
                    "A quantidade de participantes excede a capacidade " +
                            "da sala, que é de " +
                            sala.getCapacidade() +
                            " pessoas."
            );
        }
    }

    private void validarConflito(
            Sala sala,
            CriarReservaRequest request
    ) {

        long quantidadeConflitos =
                reservaRepository.contarConflitos(
                        sala.getId(),
                        STATUS_QUE_BLOQUEIAM_HORARIO,
                        request.inicio(),
                        request.fim()
                );

        if (quantidadeConflitos > 0) {
            throw new ReservaConflitoException();
        }
    }

    private String normalizarJustificativa(String justificativa) {
        if (justificativa == null || justificativa.isBlank()) {
            return null;
        }

        return justificativa.trim();
    }

    private ReservaResponse converterParaResponse(Reserva reserva) {
        return new ReservaResponse(
                reserva.getId(),

                reserva.getUsuario().getId(),
                reserva.getUsuario().getNome(),
                reserva.getUsuario().getEmail(),

                reserva.getSala().getId(),
                reserva.getSala().getNome(),

                reserva.getInicio(),
                reserva.getFim(),
                reserva.getQuantidadeParticipantes(),
                reserva.getJustificativa(),
                reserva.getStatus()
        );
    }

    @Transactional(readOnly = true)
    public List<ReservaResponse> listarMinhasReservas(
            String emailUsuario
    ) {
        return reservaRepository
                .buscarPorEmailUsuario(emailUsuario)
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    /// cancelamento ////

    private void validarProprietario(
            Reserva reserva,
            String emailUsuario
    ) {
        boolean pertenceAoUsuario = reserva
                .getUsuario()
                .getEmail()
                .equalsIgnoreCase(emailUsuario);

        if (!pertenceAoUsuario) {
            throw new ReservaNaoPertenceAoUsuarioException();
        }
    }

    private void validarPossibilidadeDeCancelamento(Reserva reserva) {
        if (reserva.getStatus() != ReservaStatus.PENDENTE
                && reserva.getStatus() != ReservaStatus.APROVADA) {

            throw new ReservaInvalidaException(
                    "A reserva não pode ser cancelada no status atual: "
                            + reserva.getStatus()
            );
        }

        if (!LocalDateTime.now().isBefore(reserva.getInicio())) {
            throw new ReservaInvalidaException(
                    "Não é possível cancelar uma reserva que já começou."
            );
        }
    }

    @Transactional
    public ReservaResponse cancelar(
            Long reservaId,
            String emailUsuario
    ) {
        Reserva reserva = buscarReservaPorId(reservaId);

        validarProprietario(
                reserva,
                emailUsuario
        );

        validarPossibilidadeDeCancelamento(reserva);

        reserva.setStatus(ReservaStatus.CANCELADA);

        return converterParaResponse(reserva);
    }

    @Transactional(readOnly = true)
    public List<ReservaResponse> listarTodas() {
        return reservaRepository.buscarTodas()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    /// aprovado/rejeitado ///

    private Reserva buscarReservaPorId(Long reservaId) {
        return reservaRepository.findById(reservaId)
                .orElseThrow(() ->
                        new ReservaNaoEncontradaException(reservaId)
                );
    }

    private void validarReservaPendente(Reserva reserva) {
        if (reserva.getStatus() != ReservaStatus.PENDENTE) {
            throw new ReservaInvalidaException(
                    "A reserva não pode ser alterada porque seu status atual é: "
                            + reserva.getStatus()
            );
        }
    }

    @Transactional
    public ReservaResponse aprovar(Long reservaId) {
        Reserva reserva = buscarReservaPorId(reservaId);

        validarReservaPendente(reserva);

        reserva.setStatus(ReservaStatus.APROVADA);

        return converterParaResponse(reserva);
    }

    @Transactional
    public ReservaResponse rejeitar(Long reservaId) {
        Reserva reserva = buscarReservaPorId(reservaId);

        validarReservaPendente(reserva);

        reserva.setStatus(ReservaStatus.REJEITADA);

        return converterParaResponse(reserva);
    }

    /// reserva por ID ///
    @Transactional(readOnly = true)
    public ReservaResponse buscarPorId(
            Long reservaId,
            String emailUsuario,
            boolean administrador
    ) {
        Reserva reserva = buscarReservaPorId(reservaId);

        if (!administrador) {
            validarProprietario(
                    reserva,
                    emailUsuario
            );
        }

        return converterParaResponse(reserva);
    }
}