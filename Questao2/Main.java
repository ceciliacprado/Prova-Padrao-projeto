package Questao2;

public class Main {
    public static void main(String[] args) {
        SistemaBancarioLegado legado = new SistemaBancarioLegado();
        ProcessadorTransacoes processador = new TransacaoAdapter(legado);

        RespostaModerna resposta = processador.autorizar(
                "5555 4444 3333 2222",
                450.00,
                "BRL");

        System.out.println(resposta);
    }
}
