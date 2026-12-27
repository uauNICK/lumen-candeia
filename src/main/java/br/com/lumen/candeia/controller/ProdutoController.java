package br.com.lumen.candeia.controller;

import br.com.lumen.candeia.dto.ProdutoRequest;
import br.com.lumen.candeia.model.Produto;
import br.com.lumen.candeia.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Produto criar(@Valid @RequestBody ProdutoRequest request) {
        return service.criar(request);
    }
    @PostMapping("/{id}/saida")
    public Produto registrarSaida(@PathVariable Long id, @RequestParam int quantidade) {
        return service.registrarSaida(id, quantidade);
    }
    @PostMapping("/{id}/entrada")
    public Produto registrarEntrada(@PathVariable Long id, @RequestParam int quantidade) {
        return service.registrarEntrada(id, quantidade);
    }

    @GetMapping
    public List<Produto> listar() {
        return service.listar();
    }
}