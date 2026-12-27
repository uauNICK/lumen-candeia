package br.com.lumen.candeia.service;

import br.com.lumen.candeia.dto.ProdutoRequest;
import br.com.lumen.candeia.enums.TipoMovimentacao;
import br.com.lumen.candeia.exception.CategoriaNaoEncontradaException;
import br.com.lumen.candeia.exception.ProdutoNaoEncontradoException;
import br.com.lumen.candeia.exception.SkuJaExisteException;
import br.com.lumen.candeia.model.Categoria;
import br.com.lumen.candeia.model.Movimentacao;
import br.com.lumen.candeia.model.Produto;
import br.com.lumen.candeia.repository.CategoriaRepository;
import br.com.lumen.candeia.repository.MovimentacaoRepository;
import br.com.lumen.candeia.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;
    private final CategoriaRepository categoriaRepository;
    private final MovimentacaoRepository movimentacaoRepository;

    public ProdutoService(ProdutoRepository repository,
                          CategoriaRepository categoriaRepository,
                          MovimentacaoRepository movimentacaoRepository) {
        this.repository = repository;
        this.categoriaRepository = categoriaRepository;
        this.movimentacaoRepository = movimentacaoRepository;
    }

    public Produto criar(ProdutoRequest request) {
        if (repository.existsBySku(request.sku())) {
            throw new SkuJaExisteException();
        }

        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new CategoriaNaoEncontradaException());

        Produto produto = new Produto(
                request.nome(),
                request.sku(),
                request.preco(),
                request.quantidade(),
                request.estoqueMinimo(),
                categoria
        );

        Produto salvo = repository.save(produto);

        if (request.quantidade() > 0) {
            movimentacaoRepository.save(
                    new Movimentacao(salvo, TipoMovimentacao.ENTRADA, request.quantidade()));
        }

        return salvo;
    }
    @Transactional
    public Produto registrarSaida(Long id, int quantidade) {
        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException());
        produto.baixarEstoque(quantidade);
        movimentacaoRepository.save(new Movimentacao(produto, TipoMovimentacao.SAIDA, quantidade));
        return produto;
    }
    @Transactional
    public Produto registrarEntrada(Long id, int quantidade) {
        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException());
        produto.reporEstoque(quantidade);
        movimentacaoRepository.save(new Movimentacao(produto, TipoMovimentacao.ENTRADA, quantidade));
        return produto;
    }
    public List<Produto> listar() {
        return repository.findAll();
    }
}