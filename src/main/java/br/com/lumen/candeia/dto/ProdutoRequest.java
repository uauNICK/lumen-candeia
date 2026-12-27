package br.com.lumen.candeia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ProdutoRequest(

        @NotBlank String nome,
        @NotBlank String sku,
        @NotNull @PositiveOrZero BigDecimal preco,
        @PositiveOrZero int quantidade,
        @PositiveOrZero int estoqueMinimo,
        @NotNull Long categoriaId
) {
}