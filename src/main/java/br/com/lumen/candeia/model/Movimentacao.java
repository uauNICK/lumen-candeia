package br.com.lumen.candeia.model;

import br.com.lumen.candeia.enums.TipoMovimentacao;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Getter
public class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // campo 1: qual produto foi movimentado?
    @ManyToOne(optional = false)
    @JoinColumn(name = "produto_id")
    private Produto produto;

    @Enumerated(EnumType.STRING)
    private TipoMovimentacao tipo;

    // campo 2: quantas unidades?
    private int quantidade;

    private LocalDateTime dataHora;

    protected Movimentacao() {
    }
    public Movimentacao(Produto produto, TipoMovimentacao tipo, int quantidade) {
        this.produto = produto;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.dataHora = LocalDateTime.now();
    }
}