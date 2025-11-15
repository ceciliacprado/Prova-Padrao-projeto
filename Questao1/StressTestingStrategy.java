package Questao1;

/**
 * Strategy concreta: Stress Testing (dummy).
 */
public class StressTestingStrategy implements ICalculoRisco {

    @Override
    public String calcular(RiscoParameters params) {
        // Dummy: aplica "choque" fixo e calcula impacto
        double shockFactor = 0.3; // 30% shock
        double impact = params.getPortfolioValue() * shockFactor;
        return String.format("[Stress] Resultado (dummy): impacto=%.2f (choque %.2f) — usando %s",
                impact, shockFactor, params.toString());
    }
}
