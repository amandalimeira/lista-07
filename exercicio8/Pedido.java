package exercicio8;

import java.math.BigDecimal;

public class Pedido {
    private final String cep;
    private final BigDecimal valor;
    private CalculadoraFrete calculadoraFrete;

    public Pedido(String cep, BigDecimal valor, CalculadoraFrete calculadoraFrete) {
        if (cep == null || !cep.matches("\\d{8}")) {
            throw new CepInvalidoException("CEP inválido");
        }
        this.cep = cep;
        this.valor = valor;
        this.calculadoraFrete = calculadoraFrete;
    }

    public String getCep() {
        return cep;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setCalculadoraFrete(CalculadoraFrete calculadoraFrete) {
        this.calculadoraFrete = calculadoraFrete;
    }

    public BigDecimal calcularFrete() {
        return calculadoraFrete.calcular(this);
    }
}
