package exercicio7;

import java.math.BigDecimal;

public class Funcionario implements Identificavel<Long> {
    private final Long id;
    private final String nome;
    private final BigDecimal salario;

    public Funcionario(Long id, String nome, BigDecimal salario) {
        this.id = id;
        this.nome = nome;
        this.salario = salario;
    }

    @Override
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getSalario() {
        return salario;
    }
}
