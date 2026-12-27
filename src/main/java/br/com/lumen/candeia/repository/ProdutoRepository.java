package br.com.lumen.candeia.repository;

import br.com.lumen.candeia.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    Boolean existsBySku(String sku);}