package br.com.lumen.candeia.exception;

public class CategoriaJaExistenteException extends RuntimeException {

    public CategoriaJaExistenteException() {
        super("Categoria com esse nome já existe.");
    }
}