package Questao4;

/**
 * Demonstração dos requisitos:
 * - validadores 3 (RegrasFiscais) e 5 (SefazService) só executam se anteriores
 * passaram (ordem sequencial garante)
 * - DatabaseValidator faz rollback se alguma validação posterior falhar
 * - Circuit breaker abre após 3 falhas (aqui simuladas)
 * - Timeout individual por validador
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Configura circuit breaker com threshold = 3
        CircuitBreaker cb = new CircuitBreaker(3);
        ChainController chain = new ChainController(cb);

        // Timeouts em ms para cada validador (exemplo)
        chain.add(new SchemaValidator(1000));
        chain.add(new CertificadoValidator(1000));
        chain.add(new RegrasFiscaisValidator(1000)); // 3
        chain.add(new DatabaseValidator(2000)); // 4 (rollbackable)
        chain.add(new SefazServiceValidator(3000)); // 5

        // Caso 1: documento válido — tudo passa
        Document doc1 = new Document("<xml>ok</xml>", "1001", 1000.0);
        System.out.println("=== Execução 1 (esperado: OK) ===");
        System.out.println(chain.execute(doc1).message);
        System.out.println("Estado final do doc: " + doc1);

        // Caso 2: duplicidade no banco — DatabaseValidator detecta duplicado
        Document doc2 = new Document("<xml>ok</xml>", "1002", 500.0);
        System.out.println("\n=== Execução 2 (inserção ok) ===");
        System.out.println(chain.execute(doc2).message);
        System.out.println("Estado final do doc2: " + doc2);

        // Re-executa com mesmo número -> duplicado fará falhar e nada ficará inserido
        Document doc2dup = new Document("<xml>ok</xml>", "1002", 500.0);
        System.out.println("\n=== Execução 3 (duplicado -> falha e rollback) ===");
        System.out.println(chain.execute(doc2dup).message);
        System.out.println("Estado final do doc2dup: " + doc2dup);

        // Caso 3: falha no SEFAZ (numero terminando em 5) — DB inseriu mas SEFAZ falha
        // -> rollback do DB
        Document doc3 = new Document("<xml>ok</xml>", "1005", 200.0);
        System.out.println("\n=== Execução 4 (SEFAZ falha -> rollback do DB) ===");
        System.out.println(chain.execute(doc3).message);
        System.out.println("Estado final do doc3: " + doc3);

        // Caso 4: vários erros para acionar circuit breaker
        Document bad1 = new Document("<invalid>", "2001", 100.0); // schema invalid
        Document bad2 = new Document("<invalid>", "2002", 100.0);
        Document bad3 = new Document("<invalid>", "2003", 100.0);
        System.out.println("\n=== Execução 5,6,7 (provocar 3 falhas para abrir circuit breaker) ===");
        System.out.println(chain.execute(bad1).message);
        System.out.println(chain.execute(bad2).message);
        System.out.println(chain.execute(bad3).message);

        // Tentar executar após circuit breaker aberto
        Document afterCb = new Document("<xml>ok</xml>", "3001", 100.0);
        System.out.println("\n=== Execução 8 (após circuit breaker aberto — abortado) ===");
        System.out.println(chain.execute(afterCb).message);
    }
}
