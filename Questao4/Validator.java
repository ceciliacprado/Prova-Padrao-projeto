package Questao4;

import java.util.concurrent.TimeUnit;

/**
 * Interface para validadores. Cada validador deve implementar validate().
 * timeLimitMillis define timeout individual.
 */
public interface Validator {
    ValidationResult validate(Document doc) throws Exception;

    String getName();

    long getTimeoutMillis(); // timeout individual

    default boolean isRollbackable() {
        return false;
    }

    default void rollback(Document doc) {
        /* no-op by default */ }
}
