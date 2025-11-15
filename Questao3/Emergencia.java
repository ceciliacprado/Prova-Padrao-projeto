package Questao3;

public class Emergencia implements EstadoUsina {
    @Override
    public void avaliar(UsinaNuclear usina) {
        System.out.println("🚨 EMERGÊNCIA ATIVADA! BLOQUEIO TOTAL DO SISTEMA.");
    }
}
