package exercicio3;

import java.math.BigDecimal;
import java.util.*;

public class FuncionarioDemo {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Gerente("Ana", new BigDecimal("10000")));
        funcionarios.add(new Desenvolvedor("Bruno", new BigDecimal("8000")));
        funcionarios.add(new Gerente("Carlos", new BigDecimal("12000")));
        funcionarios.add(new Desenvolvedor("Diana", new BigDecimal("9000")));

        for (Funcionario f : funcionarios) {
            System.out.println(f.getNome() + " | Salário: " + f.getSalario() + " | Bônus: " + f.calcularBonus());
        }
    }
}
