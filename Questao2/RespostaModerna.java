package Questao2;

public class RespostaModerna {
    private boolean aprovado;
    private String codigoAutorizacao;

    public RespostaModerna(boolean aprovado, String codigoAutorizacao) {
        this.aprovado = aprovado;
        this.codigoAutorizacao = codigoAutorizacao;
    }

    @Override
    public String toString() {
        return aprovado
                ? "Transação aprovada. Código: " + codigoAutorizacao
                : "Transação rejeitada.";
    }
}
