package Primeiraquestao;

public class Main {
    public static void main(String[] args) {

    RelatorioFactory diaria = new RelatorioDiarioFactory();
        diaria.processarRelatorio();

        RelatorioFactory semanal = new RelatorioSemanalFactory();
        semanal.processarRelatorio();
    }
}
