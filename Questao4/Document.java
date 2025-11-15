package Questao4;

/**
 * Representa o documento fiscal eletrônico (NF-e) simplificado.
 * Contém apenas campos suficientes para a prova: xml (String), numero,
 * impostos, certificadoValido, etc.
 */
public class Document {
    public String xml;
    public String numero;
    public double valor;
    public boolean certificadoValido = true;
    public boolean revogado = false;
    public boolean inseridoNoBanco = false; // usado pelo DatabaseValidator
    public boolean marcadoDuplicado = false;
    public String protocoloSefaz = null;

    public Document(String xml, String numero, double valor) {
        this.xml = xml;
        this.numero = numero;
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Document{numero='" + numero + "', valor=" + valor + ", certificadoValido="
                + certificadoValido + ", inseridoNoBanco=" + inseridoNoBanco + ", protocoloSefaz="
                + protocoloSefaz + "}";
    }
}
