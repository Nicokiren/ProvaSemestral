package Primeiraquestao;
public class RelatorioDiario implements Relatorio {

    @Override
    public void preparar() {
        System.out.println("Preparando Relatório Diário: coletando dados do dia, métricas rápidas...");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando Relatório Diário em formato PDF.");
    }
}
