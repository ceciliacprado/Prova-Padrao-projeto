package Questao1;

/**
 * Strategy concreta: Expected Shortfall (dummy).
 */
public class ExpectedShortfallStrategy implements ICalculoRisco {

    @Override
    public String calcular(RiscoParameters params) {
        // Cálculo dummy alternativo
        double es = params.getPortfolioValue() * (params.getConfidenceLevel() / 100.0) * 0.015
                * params.getHorizonDays();
        return String.format("[ES] Resultado (dummy): %.2f — usando %s", es, params.toString());
    }
}
