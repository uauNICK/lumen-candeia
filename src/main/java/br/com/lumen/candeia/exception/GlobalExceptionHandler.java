package br.com.lumen.candeia.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CategoriaJaExistenteException.class)
    public ResponseEntity<String> categoriaJaExistente(CategoriaJaExistenteException e) {
        // retorne status 409 com a mensagem da exceção
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
}