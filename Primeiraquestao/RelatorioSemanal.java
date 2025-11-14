package Primeiraquestao;

public class RelatorioSemanal implements Relatorio {

    @Override
    public void preparar() {
        System.out.println("Preparando Relatório Semanal: agregando dados, priorizando tendências...");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando Relatório Semanal em formato Excel.");
    }
}
