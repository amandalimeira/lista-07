package exercicio4;

public class Trem implements IMeioTransporte {
    private int velocidade = 0;
    private static final int MAX = 300;
    private static final int MIN = 0;

    @Override
    public void acelerar() throws OperacaoInvalidaException {
        if (velocidade + 50 > MAX) throw new OperacaoInvalidaException("Trem já na velocidade máxima!");
        velocidade += 50;
    }

    @Override
    public void frear() throws OperacaoInvalidaException {
        if (velocidade - 50 < MIN) throw new OperacaoInvalidaException("Trem já parado!");
        velocidade -= 50;
    }

    @Override
    public int getVelocidade() {
        return velocidade;
    }
}
