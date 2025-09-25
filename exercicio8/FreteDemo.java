package exercicio8;

import java.math.BigDecimal;

public class FreteDemo {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("12345678", new BigDecimal("500.00"), new FreteSedex());
        System.out.println("Frete Sedex: " + pedido.calcularFrete());
        pedido.setCalculadoraFrete(new FretePac());
        System.out.println("Frete PAC: " + pedido.calcularFrete());
        pedido.setCalculadoraFrete(new FreteRetiradaNaLoja());
        System.out.println("Frete Retirada: " + pedido.calcularFrete());
        // Estratégia promocional: frete grátis acima de 300
        pedido.setCalculadoraFrete(p -> p.getValor().compareTo(new BigDecimal("300")) > 0 ? BigDecimal.ZERO : new BigDecimal("20.00"));
        System.out.println("Frete Promocional: " + pedido.calcularFrete());
        // Testa CEP inválido
        try {
            new Pedido("abc", new BigDecimal("100"), new FreteSedex());
        } catch (CepInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
