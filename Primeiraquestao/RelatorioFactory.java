package Primeiraquestao;

public abstract class RelatorioFactory {
    public abstract Relatorio criarRelatorio();

    public void processarRelatorio() {
        Relatorio rel = criarRelatorio();
        rel.preparar();
        rel.gerar();
    }
}
