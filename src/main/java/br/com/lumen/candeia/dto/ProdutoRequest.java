package br.com.lumen.candeia.dto;

import java.math.BigDecimal;

public record ProdutoRequest(
        String nome,
        String sku,
        BigDecimal preco,
        int quantidade,
        int estoqueMinimo,
        Long categoriaId
) {
}