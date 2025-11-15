package Questao3;

public class ModoManutencao implements EstadoUsina {
    @Override
    public void avaliar(UsinaNuclear usina) {
        System.out.println("🔧 MODO MANUTENÇÃO — Nenhuma transição de estado será aplicada.");
    }
}
