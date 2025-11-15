package Questao3;

public class OperacaoNormal implements EstadoUsina {
    @Override
    public void avaliar(UsinaNuclear usina) {
        System.out.println("Estado: OPERACAO NORMAL");

        if (usina.temperatura > 300) {
            System.out.println("Temperatura acima de 300°C! Indo para ALERTA AMARELO.");
            usina.setEstado(new AlertaAmarelo());
        }
    }
}
