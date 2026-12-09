
package com.medpro.medpro.config;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> tratarErroDeRegra(
            ResponseStatusException exception) {

        String mensagem = exception.getReason() != null
            ? exception.getReason()
            : "Não foi possível processar a solicitação.";

        return ResponseEntity
            .status(exception.getStatusCode())
            .body(Map.of("mensagem", mensagem));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<Map<String, String>>> tratarErroDeValidacao(
            MethodArgumentNotValidException exception) {

        List<Map<String, String>> erros = exception.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(this::converterErro)
            .toList();

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(erros);
    }

    private Map<String, String> converterErro(FieldError erro) {

        return Map.of(
            "campo", erro.getField(),
            "mensagem", erro.getDefaultMessage() != null
                ? erro.getDefaultMessage()
                : "Valor inválido."
        );
    }
}
