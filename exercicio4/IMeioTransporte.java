package exercicio4;

public interface IMeioTransporte {
    void acelerar() throws OperacaoInvalidaException;
    void frear() throws OperacaoInvalidaException;
    int getVelocidade();
}
