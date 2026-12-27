package br.com.lumen.candeia.exception;

public class CategoriaNaoEncontradaException extends RuntimeException {

    public CategoriaNaoEncontradaException() {
        super("Categoria não encontrada.");
    }
}