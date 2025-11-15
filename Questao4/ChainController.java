package Questao4;

import java.util.ArrayList;
import java.util.List;

/**
 * Controlador da cadeia de validadores com suporte:
 * - execução sequencial
 * - skip condicional do próximo (skipNext)
 * - circuit breaker (fecha após threshold de falhas)
 * - rollback para validadores rollbackable caso alguma validação posterior
 * falhe
 */
public class ChainController {

    private final List<Validator> validators = new ArrayList<>();
    private final CircuitBreaker circuitBreaker;

    public ChainController(CircuitBreaker circuitBreaker) {
        this.circuitBreaker = circuitBreaker;
    }

    public void add(Validator v) {
        validators.add(v);
    }

    /**
     * Executa a cadeia conforme regras:
     * - se circuit breaker aberto: aborta
     * - validações 3 e 5 (índices) só executam se anteriores passaram: isso é
     * natural na ordem sequencial
     * - suporta skipNext: se validator retornar skipNext==true pula o próximo
     * - mantém lista de rollbackables executados para reverter em caso de falha
     * posterior
     */
    public ValidationResult execute(Document doc) {
        if (circuitBreaker.isOpen()) {
            return ValidationResult.fail("Circuit breaker aberto. Execução abortada.");
        }

        List<Validator> executedRollbackables = new ArrayList<>();
        for (int i = 0; i < validators.size(); i++) {
            Validator v = validators.get(i);
            try {
                System.out.println("[Chain] Executando: " + v.getName());
                ValidationResult res = v.validate(doc);
                if (res.passed) {
                    System.out.println("[Chain] " + v.getName() + " PASSOU: " + res.message);
                    circuitBreaker.recordSuccess();
                    if (v.isRollbackable()) {
                        executedRollbackables.add(v);
                    }
                    // skipNext logic
                    if (res.skipNext) {
                        i++; // pula próximo
                        System.out.println("[Chain] Pulando próximo validador por instrução de " + v.getName());
                    }
                    continue; // próximo validador
                } else {
                    System.out.println("[Chain] " + v.getName() + " FALHOU: " + res.message);
                    circuitBreaker.recordFailure();
                    // Em caso de falha, realiza rollback em ordem reversa dos rollbackables já
                    // executados
                    rollbackExecuted(executedRollbackables, doc);
                    return res;
                }
            } catch (Exception e) {
                System.out.println("[Chain] Exceção em " + v.getName() + ": " + e.getMessage());
                circuitBreaker.recordFailure();
                rollbackExecuted(executedRollbackables, doc);
                return ValidationResult.fail(v.getName() + " lançou exceção: " + e.getMessage());
            }
        }
        return ValidationResult.pass("Todas as validações passaram.");
    }

    private void rollbackExecuted(List<Validator> executedRollbackables, Document doc) {
        // rollback em ordem inversa
        for (int j = executedRollbackables.size() - 1; j >= 0; j--) {
            Validator rv = executedRollbackables.get(j);
            try {
                System.out.println("[Chain] Executando rollback em: " + rv.getName());
                rv.rollback(doc);
            } catch (Exception ex) {
                System.out.println("[Chain] Falha no rollback de " + rv.getName() + ": " + ex.getMessage());
            }
        }
    }
}
