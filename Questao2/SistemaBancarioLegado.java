package Questao2;

import java.util.HashMap;

public class SistemaBancarioLegado {

    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        HashMap<String, Object> resposta = new HashMap<>();

        double valor = (double) parametros.get("valor");
        boolean aprovado = valor <= 500.00; // Regra fictícia do legado

        resposta.put("status", aprovado ? "OK" : "NEGADO");
        resposta.put("codigoAutorizacao", aprovado ? "A123XYZ" : null);
        return resposta;
    }
}
