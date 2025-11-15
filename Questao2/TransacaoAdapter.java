package Questao2;

import java.util.HashMap;

public class TransacaoAdapter implements ProcessadorTransacoes {

    private SistemaBancarioLegado sistemaLegado;

    public TransacaoAdapter(SistemaBancarioLegado sistemaLegado) {
        this.sistemaLegado = sistemaLegado;
    }

    private int converterMoeda(String moeda) {
        return switch (moeda.toUpperCase()) {
            case "USD" -> 1;
            case "EUR" -> 2;
            case "BRL" -> 3;
            default -> throw new IllegalArgumentException("Moeda não suportada: " + moeda);
        };
    }

    @Override
    public RespostaModerna autorizar(String cartao, double valor, String moeda) {

        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put("numeroCartao", cartao);
        parametros.put("valor", valor);
        parametros.put("moeda", converterMoeda(moeda));

        // Campo obrigatório do legado que não existe na interface moderna
        parametros.put("bancoOrigem", "BANCO_PADRAO");

        HashMap<String, Object> respostaLegado = sistemaLegado.processarTransacao(parametros);

        boolean aprovado = "OK".equals(respostaLegado.get("status"));
        String codigo = (String) respostaLegado.get("codigoAutorizacao");

        return new RespostaModerna(aprovado, codigo);
    }
}
