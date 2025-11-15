package Questao3;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        UsinaNuclear usina = new UsinaNuclear();

        usina.executarControle(); // DESLIGADA → OPERACAO
        usina.temperatura = 320;
        usina.executarControle(); // → AMARELO

        Thread.sleep(31000);
        usina.temperatura = 450;
        usina.executarControle(); // → VERMELHO

        usina.falhaResfriamento = true;
        usina.executarControle(); // → EMERGENCIA
    }
}
