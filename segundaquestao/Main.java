package segundaquestao;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente(500000, 40);

        CalculadoraRisco calc = new CalculadoraRisco();

        calc.setEstrategia(new RiscoAgressivo());
        System.out.println("Risco agressivo: " + calc.executarCalculo(cliente));

        calc.setEstrategia(new RiscoModerado());
        System.out.println("Risco moderado: " + calc.executarCalculo(cliente));

        calc.setEstrategia(new RiscoConservador());
        System.out.println("Risco conservador: " + calc.executarCalculo(cliente));
    }
}
