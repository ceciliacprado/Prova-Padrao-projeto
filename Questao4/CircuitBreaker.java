package Questao4;

/**
 * Circuit breaker simples que interrompe a cadeia se o número de falhas
 * consecutivas atingir threshold.
 */
public class CircuitBreaker {
    private final int threshold;
    private int failureCount = 0;
    private boolean open = false;

    public CircuitBreaker(int threshold) {
        this.threshold = threshold;
    }

    public synchronized void recordSuccess() {
        failureCount = 0;
    }

    public synchronized void recordFailure() {
        failureCount++;
        if (failureCount >= threshold) {
            open = true;
            System.out.println("[CircuitBreaker] ABERTO após " + failureCount + " falhas.");
        }
    }

    public synchronized boolean isOpen() {
        return open;
    }

    public synchronized void reset() {
        failureCount = 0;
        open = false;
    }
}
