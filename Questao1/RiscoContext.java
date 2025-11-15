package Questao1;

/**
 * Contexto que usa uma estratégia de cálculo de risco. Permite trocar a
 * estratégia em tempo de execução.
 *
 * Decisão de design (documentada):
 * - Este objeto representa o "context" do padrão Strategy. Ele não contém
 * lógica de cálculo,
 * apenas delega para a estratégia atual. Isso respeita SRP (escolha única de
 * responsabilidade)
 * e facilita OCP (novas estratégias podem ser adicionadas sem alterar o
 * contexto).
 */
public class RiscoContext {
    private ICalculoRisco estrategia;
    private RiscoParameters params;

    public RiscoContext(ICalculoRisco estrategia, RiscoParameters params) {
        this.estrategia = estrategia;
        this.params = params;
    }

    public void setEstrategia(ICalculoRisco estrategia) {
        this.estrategia = estrategia;
    }

    public ICalculoRisco getEstrategia() {
        return estrategia;
    }

    public void setParams(RiscoParameters params) {
        this.params = params;
    }

    public RiscoParameters getParams() {
        return params;
    }

    /**
     * Executa o cálculo delegando para a estratégia atual.
     */
    public String executarCalculo() {
        if (estrategia == null) {
            throw new IllegalStateException("Estratégia de cálculo de risco não foi definida.");
        }
        return estrategia.calcular(params);
    }
}
