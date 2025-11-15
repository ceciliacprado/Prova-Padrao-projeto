package Questao4;

import java.util.concurrent.*;

/**
 * Implementação base que provê execução com timeout usando ExecutorService.
 * Também guarda nome e timeout.
 */
public abstract class AbstractValidator implements Validator {
    private final String name;
    private final long timeoutMillis;
    private static final ExecutorService executor = Executors.newCachedThreadPool();

    public AbstractValidator(String name, long timeoutMillis) {
        this.name = name;
        this.timeoutMillis = timeoutMillis;
    }

    protected abstract ValidationResult doValidate(Document doc) throws Exception;

    @Override
    public ValidationResult validate(Document doc) throws Exception {
        Callable<ValidationResult> task = () -> doValidate(doc);
        Future<ValidationResult> future = executor.submit(task);
        try {
            return future.get(timeoutMillis, TimeUnit.MILLISECONDS);
        } catch (TimeoutException te) {
            future.cancel(true);
            return ValidationResult.fail(name + " TIMEOUT after " + timeoutMillis + "ms");
        } catch (ExecutionException ee) {
            Throwable cause = ee.getCause();
            return ValidationResult.fail(name + " failed with exception: " + cause.getMessage());
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
            return ValidationResult.fail(name + " interrupted");
        }
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getTimeoutMillis() {
        return timeoutMillis;
    }
}
