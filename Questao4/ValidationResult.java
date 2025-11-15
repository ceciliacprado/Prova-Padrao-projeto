package Questao4;

/**
 * Resultado de uma validação.
 * - passed: se a validação passou
 * - message: texto explicativo
 * - skipNext: se true instrui a cadeia a pular o próximo validador
 * (condicional)
 */
public class ValidationResult {
    public final boolean passed;
    public final String message;
    public final boolean skipNext;

    private ValidationResult(boolean passed, String message, boolean skipNext) {
        this.passed = passed;
        this.message = message;
        this.skipNext = skipNext;
    }

    public static ValidationResult pass(String message) {
        return new ValidationResult(true, message, false);
    }

    public static ValidationResult pass(String message, boolean skipNext) {
        return new ValidationResult(true, message, skipNext);
    }

    public static ValidationResult fail(String message) {
        return new ValidationResult(false, message, false);
    }
}
