package segundaquestao;

public class CalculadoraRisco {
    private EstrategiaRisco estrategia;

    public void setEstrategia(EstrategiaRisco estrategia) {
        this.estrategia = estrategia;
    }

    public double executarCalculo(Cliente cliente) {
        return estrategia.calcularRisco(cliente);
    }
}
