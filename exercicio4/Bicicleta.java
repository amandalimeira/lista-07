package exercicio4;

public class Bicicleta implements IMeioTransporte {
    private int velocidade = 0;
    private static final int MAX = 40;
    private static final int MIN = 0;

    @Override
    public void acelerar() throws OperacaoInvalidaException {
        if (velocidade + 5 > MAX) throw new OperacaoInvalidaException("Bicicleta já na velocidade máxima!");
        velocidade += 5;
    }

    @Override
    public void frear() throws OperacaoInvalidaException {
        if (velocidade - 5 < MIN) throw new OperacaoInvalidaException("Bicicleta já parada!");
        velocidade -= 5;
    }

    @Override
    public int getVelocidade() {
        return velocidade;
    }
}
