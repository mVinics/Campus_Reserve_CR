package com.tds_proj_final.proj.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ProblemDetail> tratarRecursoNaoEncontrado(
            RecursoNaoEncontradoException exception
    ) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                exception.getMessage()
        );

        problema.setTitle("Recurso não encontrado");

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(problema);
    }

    @ExceptionHandler(SalaNaoEncontradaException.class)
    public ResponseEntity<ProblemDetail> tratarSalaNaoEncontrada(
            SalaNaoEncontradaException exception
    ) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                exception.getMessage()
        );

        problema.setTitle("Sala não encontrada");

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(problema);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> tratarErroDeValidacao(
            MethodArgumentNotValidException exception
    ) {
        Map<String, String> erros = exception
                .getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        erro -> erro.getField(),
                        erro -> Optional.ofNullable(erro.getDefaultMessage())
                                .orElse("Valor inválido"),
                        (primeiroErro, segundoErro) -> primeiroErro,
                        LinkedHashMap::new
                ));

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Um ou mais campos enviados são inválidos."
        );

        problema.setTitle("Erro de validação");
        problema.setProperty("erros", erros);

        return ResponseEntity
                .badRequest()
                .body(problema);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> tratarJsonInvalido(
            HttpMessageNotReadableException exception
    ) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "O corpo da requisição está inválido ou possui valores incompatíveis."
        );

        problema.setTitle("Requisição inválida");

        return ResponseEntity
                .badRequest()
                .body(problema);
    }

    //e-mail duplicado
    @ExceptionHandler(EmailJaCadastradoException.class)
    public ResponseEntity<ProblemDetail> tratarEmailJaCadastrado(
            EmailJaCadastradoException exception
    ) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                exception.getMessage()
        );

        problema.setTitle("E-mail já cadastrado");

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(problema);
    }

    @ExceptionHandler(ReservaInvalidaException.class)
    public ResponseEntity<ProblemDetail> tratarReservaInvalida(
            ReservaInvalidaException exception
    ) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.UNPROCESSABLE_ENTITY,
                exception.getMessage()
        );

        problema.setTitle("Reserva inválida");

        return ResponseEntity
                .status(HttpStatus.UNPROCESSABLE_ENTITY)
                .body(problema);
    }

    @ExceptionHandler(ReservaConflitoException.class)
    public ResponseEntity<ProblemDetail> tratarConflitoDeReserva(
            ReservaConflitoException exception
    ) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                exception.getMessage()
        );

        problema.setTitle("Conflito de horário");

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(problema);
    }

    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<ProblemDetail> tratarUsuarioNaoEncontrado(
            UsuarioNaoEncontradoException exception
    ) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                exception.getMessage()
        );

        problema.setTitle("Usuário não encontrado");

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(problema);
    }

    //Reserva nao encontrada
    @ExceptionHandler(ReservaNaoEncontradaException.class)
    public ResponseEntity<ProblemDetail> tratarReservaNaoEncontrada(
            ReservaNaoEncontradaException exception
    ) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                exception.getMessage()
        );

        problema.setTitle("Reserva não encontrada");

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(problema);
    }

    //Reserva nao pertence ao usuario
    @ExceptionHandler(ReservaNaoPertenceAoUsuarioException.class)
    public ResponseEntity<ProblemDetail> tratarReservaNaoPertenceAoUsuario(
            ReservaNaoPertenceAoUsuarioException exception
    ) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.FORBIDDEN,
                exception.getMessage()
        );

        problema.setTitle("Operação não permitida");

        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(problema);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ProblemDetail> tratarViolacaoDeIntegridade(
            DataIntegrityViolationException exception
    ) {

        ProblemDetail problema =
                ProblemDetail.forStatusAndDetail(
                        HttpStatus.CONFLICT,
                        "Não é possível excluir este registro porque ele possui dados relacionados."
                );

        problema.setTitle(
                "Registro possui relacionamentos"
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(problema);
    }

}