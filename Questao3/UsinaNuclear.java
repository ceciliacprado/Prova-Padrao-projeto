package Questao3;

public class UsinaNuclear {

    private EstadoUsina estadoAtual;
    public int temperatura;
    public boolean falhaResfriamento;
    public boolean manutencaoAtivada;

    public UsinaNuclear() {
        this.estadoAtual = new Desligada(); // Estado inicial
    }

    public void setEstado(EstadoUsina novoEstado) {
        if (!manutencaoAtivada) {
            this.estadoAtual = novoEstado;
        } else {
            this.estadoAtual = new ModoManutencao();
        }
    }

    public void ativarManutencao() {
        manutencaoAtivada = true;
        this.estadoAtual = new ModoManutencao();
    }

    public void desativarManutencao() {
        manutencaoAtivada = false;
        this.estadoAtual = new OperacaoNormal();
    }

    public void executarControle() {
        estadoAtual.avaliar(this);
    }
}
