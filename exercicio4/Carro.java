package exercicio4;

public class Carro implements IMeioTransporte {
    private int velocidade = 0;
    private static final int MAX = 180;
    private static final int MIN = 0;

    @Override
    public void acelerar() throws OperacaoInvalidaException {
        if (velocidade + 20 > MAX) throw new OperacaoInvalidaException("Carro já na velocidade máxima!");
        velocidade += 20;
    }

    @Override
    public void frear() throws OperacaoInvalidaException {
        if (velocidade - 20 < MIN) throw new OperacaoInvalidaException("Carro já parado!");
        velocidade -= 20;
    }

    @Override
    public int getVelocidade() {
        return velocidade;
    }
}
