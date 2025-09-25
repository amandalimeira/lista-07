package exercicio5;

import java.math.BigDecimal;
import java.util.*;

public class PagamentoDemo {
    public static void main(String[] args) {
        List<FormaPagamento> formas = Arrays.asList(
            new CartaoCredito("1234567812345678"),
            new Boleto("12345678901234567890123456789012345678901234567"),
            new Pix("amanda@email.com")
        );
        for (FormaPagamento f : formas) {
            try {
                f.processarPagamento(new BigDecimal("100.00"));
            } catch (PagamentoInvalidoException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        // Testa erros
        try {
            new CartaoCredito("123").processarPagamento(new BigDecimal("50.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        try {
            new Boleto("abc").processarPagamento(new BigDecimal("50.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        try {
            new Pix("").processarPagamento(new BigDecimal("50.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
