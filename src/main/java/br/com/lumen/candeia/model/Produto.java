package br.com.lumen.candeia.model;

import br.com.lumen.candeia.exception.EstoqueInsuficienteException;
import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;

@Entity
@Getter
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(nullable = false, unique = true)
    private String sku;

    private BigDecimal preco;
    private int quantidade;
    private int estoqueMinimo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @Version
    private Long versao;


    protected Produto() {

    }

    public Produto(String nome, String sku, BigDecimal preco, int quantidade, int estoqueMinimo, Categoria categoria) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do produto não deve ser nulo ou vazio.");
        }
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU do produto não deve ser nulo ou vazio.");
        }
        if (preco == null || preco.signum() < 0) {
            throw new IllegalArgumentException("Preço do produto não deve ser nulo ou negativo.");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade do produto não deve ser negativa.");
        }
        if (estoqueMinimo < 0) {
            throw new IllegalArgumentException("Estoque mínimo do produto não deve ser negativo.");
        }
        if(categoria == null) {
            throw new IllegalArgumentException("Categoria do produto não deve ser nula.");
        }

        this.nome = nome;
        this.sku = sku;
        this.preco = preco;
        this.quantidade = quantidade;
        this.estoqueMinimo = estoqueMinimo;
        this.categoria = categoria;
    }

    public void baixarEstoque(int valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor para baixar estoque deve ser maior que zero.");
        }
        if (quantidade < valor) {
            throw new EstoqueInsuficienteException();
        }
        this.quantidade -= valor;
    }
        public void reporEstoque(int valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor para repor estoque deve ser maior que zero.");
        }
        this.quantidade += valor;
    }
}