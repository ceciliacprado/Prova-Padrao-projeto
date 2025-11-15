package Questao1;

/**
 * Demonstração simples: instancia parâmetros e troca entre 3 estratégias em
 * tempo de execução.
 *
 * Saída esperada: mensagens de texto (cálculo dummy) para cada estratégia.
 */
public class Main {
    public static void main(String[] args) {
        RiscoParameters params = new RiscoParameters(1_000_000.00, 99.0, 10);

        // Cria estratégias
        ICalculoRisco var = new ValueAtRiskStrategy();
        ICalculoRisco es = new ExpectedShortfallStrategy();
        ICalculoRisco stress = new StressTestingStrategy();

        // Contexto iniciando com VaR
        RiscoContext context = new RiscoContext(var, params);
        System.out.println(context.executarCalculo());

        // Troca para Expected Shortfall em runtime
        context.setEstrategia(es);
        System.out.println(context.executarCalculo());

        // Troca para Stress Testing em runtime
        context.setEstrategia(stress);
        System.out.println(context.executarCalculo());

        // Demonstra troca de parâmetros (contexto complexo compartilhado)
        context.setParams(new RiscoParameters(500_000.00, 95.0, 5));
        System.out.println("\n--- Após mudança de parâmetros no contexto ---");
        context.setEstrategia(var);
        System.out.println(context.executarCalculo());
        context.setEstrategia(es);
        System.out.println(context.executarCalculo());
    }
}