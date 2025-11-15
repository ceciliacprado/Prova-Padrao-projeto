package Questao1;

/**
 * Strategy concreta: Value at Risk (dummy).
 *
 * No código real isso faria cálculos estatísticos sofisticados; aqui retornamos
 * uma mensagem
 * demonstrando uso dos parâmetros.
 */
public class ValueAtRiskStrategy implements ICalculoRisco {

    @Override
    public String calcular(RiscoParameters params) {
        // Cálculo dummy: apenas formata uma mensagem usando os parâmetros
        double vag = params.getPortfolioValue() * params.getConfidenceLevel() * 0.01 * params.getHorizonDays();
        return String.format("[VaR] Resultado (dummy): %.2f — usando %s", vag, params.toString());
    }
}
