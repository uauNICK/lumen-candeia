package br.com.lumen.candeia.service;

import br.com.lumen.candeia.model.Movimentacao;
import br.com.lumen.candeia.repository.MovimentacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository repository;

    public MovimentacaoService(MovimentacaoRepository repository) {
        this.repository = repository;
    }

    public List<Movimentacao> listar() {
        return repository.findAll();
    }
}