package br.com.lumen.candeia.service;

import br.com.lumen.candeia.exception.CategoriaJaExistenteException;
import br.com.lumen.candeia.model.Categoria;
import br.com.lumen.candeia.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public Categoria criar(Categoria categoria) {
        // 1. se já existir uma categoria com esse nome, lance uma exceção
        if (repository.existsByNome(categoria.getNome())) {
            throw new CategoriaJaExistenteException();
        }
        // 2. salve e retorne a categoria
        return repository.save(categoria);
    }
    public List<Categoria> listar() {
        // busque todas as categorias
        return repository.findAll();
    }
}