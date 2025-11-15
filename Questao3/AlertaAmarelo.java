package Questao3;

public class AlertaAmarelo implements EstadoUsina {
    private long inicioTempo = System.currentTimeMillis();

    @Override
    public void avaliar(UsinaNuclear usina) {
        System.out.println("Estado: ALERTA AMARELO");

        long tempo = (System.currentTimeMillis() - inicioTempo) / 1000;

        if (usina.temperatura > 400 && tempo > 30) {
            System.out.println("Temperatura crítica por mais de 30s! Indo para ALERTA VERMELHO.");
            usina.setEstado(new AlertaVermelho());
        }
        if (usina.temperatura <= 300) {
            System.out.println("Temperatura normalizada. Voltando para OPERACAO NORMAL.");
            usina.setEstado(new OperacaoNormal());
        }
    }
}
