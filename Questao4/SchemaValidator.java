package Questao4;

/**
 * Validador de schema XML vs XSD (simulado).
 * Em produção aqui iria um parser e validação contra XSD.
 */
public class SchemaValidator extends AbstractValidator {

    public SchemaValidator(long timeoutMillis) {
        super("SchemaValidator", timeoutMillis);
    }

    @Override
    protected ValidationResult doValidate(Document doc) throws Exception {
        // Dummy: considere inválido se xml contiver "<invalid>"
        if (doc.xml == null || doc.xml.isBlank()) {
            return ValidationResult.fail("XML ausente");
        }
        if (doc.xml.contains("<invalid>")) {
            return ValidationResult.fail("XML não valida contra XSD");
        }
        return ValidationResult.pass("Schema OK");
    }
}
