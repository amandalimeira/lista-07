package exercicio1;

public class ProdutoDemo {
    public static void main(String[] args) {
        try {
            Produto p1 = new Produto("Caneta", 2.5, 100);
            System.out.println("Produto criado: " + p1.getNome() + ", Preço: " + p1.getPreco() + ", Estoque: " + p1.getQuantidadeEmEstoque());
            p1.setPreco(3.0);
            p1.setQuantidadeEmEstoque(120);
            p1.setNome("Caneta Azul");
            System.out.println("Alterado: " + p1.getNome() + ", Preço: " + p1.getPreco() + ", Estoque: " + p1.getQuantidadeEmEstoque());
            // Testes inválidos
            try {
                p1.setPreco(-1);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro esperado: " + e.getMessage());
            }
            try {
                p1.setQuantidadeEmEstoque(-10);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro esperado: " + e.getMessage());
            }
            try {
                p1.setNome("");
            } catch (IllegalArgumentException e) {
                System.out.println("Erro esperado: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }
}
