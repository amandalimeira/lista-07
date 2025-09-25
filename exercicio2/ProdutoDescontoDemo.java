package exercicio2;

public class ProdutoDescontoDemo {
    public static void main(String[] args) {
        Produto p = new Produto("Notebook", 3000.0, 10);
        System.out.println("Preço antes do desconto: " + p.getPreco());
        p.aplicarDesconto(10);
        System.out.println("Preço após 10% de desconto: " + p.getPreco());
        try {
            p.aplicarDesconto(60);
        } catch (DescontoInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        try {
            p.aplicarDesconto(-5);
        } catch (DescontoInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
