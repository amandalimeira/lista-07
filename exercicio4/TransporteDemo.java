package exercicio4;

import java.util.*;

public class TransporteDemo {
    public static void main(String[] args) {
        List<IMeioTransporte> meios = Arrays.asList(
            new Carro(), new Bicicleta(), new Trem()
        );
        for (IMeioTransporte meio : meios) {
            try {
                meio.acelerar();
                meio.acelerar();
                System.out.println(meio.getClass().getSimpleName() + " velocidade: " + meio.getVelocidade());
                meio.frear();
                System.out.println(meio.getClass().getSimpleName() + " após frear: " + meio.getVelocidade());
                // Testa operação inválida
                while (true) meio.frear();
            } catch (OperacaoInvalidaException e) {
                System.out.println("Erro esperado: " + e.getMessage());
            }
        }
    }
}
