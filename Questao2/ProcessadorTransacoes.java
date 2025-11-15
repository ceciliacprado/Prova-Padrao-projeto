package Questao2;

public interface ProcessadorTransacoes {
    RespostaModerna autorizar(String cartao, double valor, String moeda);
}
