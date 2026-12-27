package br.com.lumen.candeia.exception;

public class EstoqueInsuficienteException extends RuntimeException {

    public EstoqueInsuficienteException() {
        super("Quantidade insuficiente em estoque.");
    }
}