package exercicio7;

import java.math.BigDecimal;

public class RepositoryDemo {
    public static void main(String[] args) {
        InMemoryRepository<Produto, Integer> repoProduto = new InMemoryRepository<>();
        Produto p1 = new Produto(1, "Caderno");
        Produto p2 = new Produto(2, "Lápis");
        repoProduto.salvar(p1);
        repoProduto.salvar(p2);
        System.out.println("Produtos: " + repoProduto.listarTodos());
        repoProduto.remover(1);
        System.out.println("Após remover: " + repoProduto.listarTodos());
        try {
            repoProduto.remover(99);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        InMemoryRepository<Funcionario, Long> repoFunc = new InMemoryRepository<>();
        Funcionario f1 = new Funcionario(1L, "Ana", new BigDecimal("5000"));
        repoFunc.salvar(f1);
        System.out.println("Funcionários: " + repoFunc.listarTodos());
    }
}
