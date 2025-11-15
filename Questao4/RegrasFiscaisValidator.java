package Questao4;

/**
 * Validador de regras fiscais (impostos). Deve rodar somente se anteriores
 * passaram.
 * Não modifica documento aqui — só valida.
 */
public class RegrasFiscaisValidator extends AbstractValidator {

    public RegrasFiscaisValidator(long timeoutMillis) {
        super("RegrasFiscaisValidator", timeoutMillis);
    }

    @Override
    protected ValidationResult doValidate(Document doc) throws Exception {
        // Dummy: checar se imposto calculado bate com valor esperado
        double impostoEsperado = doc.valor * 0.1; // 10% fictício
        // Simulamos que se numero terminar em "9" o cálculo está incorreto
        if (doc.numero.endsWith("9")) {
            return ValidationResult.fail("Cálculo de impostos inconsistente");
        }
        return ValidationResult.pass("Regras fiscais OK");
    }
}
