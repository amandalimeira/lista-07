package exercicio6;

import java.math.BigDecimal;
import java.util.*;

public class CarrinhoDemo {
    public static void main(String[] args) {
        Produto p1 = new Produto("Livro", new Dinheiro(new BigDecimal("50.00"), Moeda.BRL));
        Produto p2 = new Produto("Mouse", new Dinheiro(new BigDecimal("100.00"), Moeda.BRL));
        ItemCarrinho i1 = new ItemCarrinho(p1, 2);
        ItemCarrinho i2 = new ItemCarrinho(p2, 1);
        Carrinho carrinho = new Carrinho(new ArrayList<>(), BigDecimal.ZERO);
        carrinho = carrinho.adicionar(i1);
        carrinho = carrinho.adicionar(i2);
        System.out.println("Total sem desconto: " + carrinho.total());
        carrinho = carrinho.aplicarCupom(new BigDecimal("20"));
        System.out.println("Total com 20% de desconto: " + carrinho.total());
        try {
            carrinho = carrinho.aplicarCupom(new BigDecimal("40"));
        } catch (CupomInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        carrinho = carrinho.remover(i1);
        System.out.println("Total após remover item: " + carrinho.total());
    }
}
