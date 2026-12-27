package br.com.lumen.candeia.controller;

import br.com.lumen.candeia.model.Categoria;
import br.com.lumen.candeia.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Categoria criar(@RequestBody @Valid Categoria categoria) {
        // chame o service e retorne o resultado
        return service.criar(categoria);
    }
    @GetMapping
    public List<Categoria> listar() {
        // chame o service
        return service.listar();
    }
}