package Questao3;

public class AlertaVermelho implements EstadoUsina {
    @Override
    public void avaliar(UsinaNuclear usina) {
        System.out.println("Estado: ALERTA VERMELHO");

        if (usina.falhaResfriamento) {
            System.out.println("Falha no resfriamento detectada! Indo para EMERGÊNCIA.");
            usina.setEstado(new Emergencia());
        }
        if (usina.temperatura <= 350) {
            System.out.println("Temperatura estabilizando. Voltando para ALERTA AMARELO.");
            usina.setEstado(new AlertaAmarelo());
        }
    }
}
