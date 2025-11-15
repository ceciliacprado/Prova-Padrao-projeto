package Questao4;

/**
 * Validador que consulta o serviço SEFAZ (simulado).
 * Deve executar apenas se validadores anteriores passaram.
 */
public class SefazServiceValidator extends AbstractValidator {

    public SefazServiceValidator(long timeoutMillis) {
        super("SefazServiceValidator", timeoutMillis);
    }

    @Override
    protected ValidationResult doValidate(Document doc) throws Exception {
        // Dummy: se numero terminar com "5" simulamos falha no SEFAZ
        if (doc.numero.endsWith("5")) {
            return ValidationResult.fail("SEFAZ retornou erro na consulta");
        }
        // Simula protocolo retornado
        doc.protocoloSefaz = "PROTO-" + doc.numero;
        return ValidationResult.pass("Consulta SEFAZ OK, protocolo=" + doc.protocoloSefaz);
    }
}
