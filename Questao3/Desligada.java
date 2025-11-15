package Questao3;

public class Desligada implements EstadoUsina {
    @Override
    public void avaliar(UsinaNuclear usina) {
        System.out.println("Usina desligada. Iniciando operação normal...");
        usina.setEstado(new OperacaoNormal());
    }
}
