package br.com.lumen.candeia.exception;

public class SkuJaExisteException extends RuntimeException {

    public SkuJaExisteException() {
        super("Produto com esse SKU já existe.");
    }
}