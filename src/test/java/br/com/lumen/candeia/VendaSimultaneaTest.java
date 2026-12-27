package br.com.lumen.candeia;

import br.com.lumen.candeia.model.Categoria;
import br.com.lumen.candeia.model.Produto;
import br.com.lumen.candeia.repository.CategoriaRepository;
import br.com.lumen.candeia.repository.ProdutoRepository;
import br.com.lumen.candeia.service.ProdutoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class VendaSimultaneaTest {

    @Autowired ProdutoService service;
    @Autowired ProdutoRepository produtoRepository;
    @Autowired CategoriaRepository categoriaRepository;

    @Test
    void apenasUmaVendaDeveSerAceita() throws Exception {
        // prepara: um produto com 1 unidade
        Categoria categoria = new Categoria();
        categoria.setNome("Teste");
        categoriaRepository.save(categoria);

        Produto produto = produtoRepository.save(new Produto(
                "Clean Code", "TESTE-001", BigDecimal.TEN, 1, 0, categoria));

        // executa: duas vendas liberadas ao mesmo tempo
        CountDownLatch largada = new CountDownLatch(1);
        Callable<Produto> venda = () -> {
            largada.await();
            return service.registrarSaida(produto.getId(), 1);
        };

        int sucessos = 0;
        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
            List<Future<Produto>> vendas =
                    List.of(executor.submit(venda), executor.submit(venda));
            largada.countDown();

            for (Future<Produto> resultado : vendas) {
                try {
                    resultado.get();
                    sucessos++;
                } catch (ExecutionException e) {
                    System.out.println("Venda recusada: " + e.getCause().getMessage());
                }
            }
        }

        // confere
        assertEquals(1, sucessos);
        assertEquals(0, produtoRepository.findById(produto.getId())
                .orElseThrow().getQuantidade());
    }
}