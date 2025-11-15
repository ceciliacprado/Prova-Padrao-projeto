package Questao1;

/**
 * Interface que define o contrato para cálculos de risco.
 *
 * Justificativa no código: usamos uma interface para aplicar o padrão Strategy.
 * O cliente
 * depende da abstração (DIP) e cada algoritmo fica com responsabilidade única
 * (SRP).
 */
public interface ICalculoRisco {
    /**
     * Executa o cálculo de risco com base em parâmetros financeiros complexos.
     * 
     * @param params parâmetros de contexto para o cálculo
     * @return resultado do cálculo (aqui usamos String para facilitar demonstração)
     */
    String calcular(RiscoParameters params);
}