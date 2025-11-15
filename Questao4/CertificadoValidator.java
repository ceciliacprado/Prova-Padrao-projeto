package Questao4;

/**
 * Validador de certificado digital: valida expiração e revogação (simulado).
 */
public class CertificadoValidator extends AbstractValidator {

    public CertificadoValidator(long timeoutMillis) {
        super("CertificadoValidator", timeoutMillis);
    }

    @Override
    protected ValidationResult doValidate(Document doc) throws Exception {
        // Simulação: se certificadoValido == false => expirado
        if (!doc.certificadoValido) {
            return ValidationResult.fail("Certificado expirado");
        }
        if (doc.revogado) {
            return ValidationResult.fail("Certificado revogado");
        }
        return ValidationResult.pass("Certificado OK");
    }
}
