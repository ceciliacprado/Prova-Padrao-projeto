package Questao1;

/**
 * Representa um contexto complexo compartilhado entre estratégias — múltiplos
 * parâmetros financeiros.
 *
 * Mantivemos como uma classe imutável (apenas getters) para evitar efeitos
 * colaterais e
 * facilitar entendimento. Em um sistema real poderia conter séries temporais,
 * carteiras, etc.
 */
public final class RiscoParameters {
    private final double portfolioValue;
    private final double confidenceLevel;
    private final int horizonDays;

    public RiscoParameters(double portfolioValue, double confidenceLevel, int horizonDays) {
        this.portfolioValue = portfolioValue;
        this.confidenceLevel = confidenceLevel;
        this.horizonDays = horizonDays;
    }

    public double getPortfolioValue() {
        return portfolioValue;
    }

    public double getConfidenceLevel() {
        return confidenceLevel;
    }

    public int getHorizonDays() {
        return horizonDays;
    }

    @Override
    public String toString() {
        return String.format("RiscoParameters{portfolioValue=%.2f, confidenceLevel=%.2f, horizonDays=%d}",
                portfolioValue, confidenceLevel, horizonDays);
    }
}
