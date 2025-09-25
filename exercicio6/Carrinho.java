package exercicio6;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

public final class Carrinho {
    private final List<ItemCarrinho> itens;
    private final BigDecimal descontoPercentual; // 0 a 30

    public Carrinho(List<ItemCarrinho> itens, BigDecimal descontoPercentual) {
        if (itens == null) throw new IllegalArgumentException("Itens não pode ser nulo");
        if (descontoPercentual == null) descontoPercentual = BigDecimal.ZERO;
        if (descontoPercentual.compareTo(BigDecimal.ZERO) < 0 || descontoPercentual.compareTo(new BigDecimal("30")) > 0) {
            throw new CupomInvalidoException("Desconto máximo permitido: 30%");
        }
        this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
        this.descontoPercentual = descontoPercentual;
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }

    public Carrinho adicionar(ItemCarrinho item) {
        List<ItemCarrinho> novaLista = new ArrayList<>(itens);
        novaLista.add(item);
        return new Carrinho(novaLista, descontoPercentual);
    }

    public Carrinho remover(ItemCarrinho item) {
        List<ItemCarrinho> novaLista = new ArrayList<>(itens);
        novaLista.remove(item);
        return new Carrinho(novaLista, descontoPercentual);
    }

    public Carrinho aplicarCupom(BigDecimal percentual) {
        return new Carrinho(itens, percentual);
    }

    public Dinheiro total() {
        if (itens.isEmpty()) return new Dinheiro(BigDecimal.ZERO, Moeda.BRL);
        Moeda moeda = itens.get(0).getProduto().getPreco().getMoeda();
        BigDecimal soma = itens.stream()
            .map(i -> i.getProduto().getPreco().getValor().multiply(BigDecimal.valueOf(i.getQuantidade())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal desconto = soma.multiply(descontoPercentual).divide(new BigDecimal("100"), 2, RoundingMode.HALF_EVEN);
        return new Dinheiro(soma.subtract(desconto), moeda);
    }
}
