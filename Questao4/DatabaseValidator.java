package Questao4;

import java.util.HashSet;
import java.util.Set;

/**
 * Validador de banco de dados (duplicidade) — este validador modifica o
 * documento (inserção)
 * e portanto implementa rollback.
 *
 * Requisitos:
 * - deve inserir (simulado) e marcar doc.inseridoNoBanco = true
 * - se validações subsequentes falharem, ChainController acionará rollback()
 */
public class DatabaseValidator extends AbstractValidator {

    // Simula um banco simples em memória
    private static final Set<String> banco = new HashSet<>();

    public DatabaseValidator(long timeoutMillis) {
        super("DatabaseValidator", timeoutMillis);
    }

    @Override
    protected ValidationResult doValidate(Document doc) throws Exception {
        // Simula inserção: se número já existe => duplicado -> fail
        synchronized (banco) {
            if (banco.contains(doc.numero)) {
                doc.marcadoDuplicado = true;
                return ValidationResult.fail("Documento duplicado no banco");
            }
            // insere
            banco.add(doc.numero);
            doc.inseridoNoBanco = true;
        }
        return ValidationResult.pass("Inserção no banco OK (simulada)");
    }

    @Override
    public boolean isRollbackable() {
        return true;
    }

    @Override
    public void rollback(Document doc) {
        synchronized (banco) {
            if (doc.inseridoNoBanco && banco.contains(doc.numero)) {
                banco.remove(doc.numero);
                doc.inseridoNoBanco = false;
                System.out.println("[DatabaseValidator] rollback efetuado para numero=" + doc.numero);
            }
        }
    }
}
