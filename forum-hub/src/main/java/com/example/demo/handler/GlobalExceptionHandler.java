package com.example.demo.handler;

import com.example.demo.exceptions.RecursoNaoEncontradoException;
import com.example.demo.exceptions.ToplicoDuplicadoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ToplicoDuplicadoException.class)
    public ResponseEntity<Map<String, String>> handleToplicoDuplicado(ToplicoDuplicadoException ex) {
        Map<String, String> erro = new HashMap<>();
        erro.put("mensagem", ex.getMessage());
        erro.put("status", "ERRO");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Map<String, String>> handleRecursoNaoEncontrado(RecursoNaoEncontradoException ex) {
        Map<String, String> erro = new HashMap<>();
        erro.put("mensagem", ex.getMessage());
        erro.put("status", "ERRO");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        Map<String, String> erro = new HashMap<>();
        erro.put("mensagem", ex.getMessage());
        erro.put("status", "ERRO");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, Object> erros = new HashMap<>();
        Map<String, String> campos = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(erro ->
            campos.put(erro.getField(), erro.getDefaultMessage())
        );

        erros.put("mensagem", "Erro de validação");
        erros.put("status", "ERRO");
        erros.put("campos", campos);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);
    }
}
