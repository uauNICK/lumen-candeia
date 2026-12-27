package br.com.lumen.candeia.repository;


import br.com.lumen.candeia.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    Boolean existsByNome(String nome);
}
