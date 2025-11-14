package segundaquestao;

public class RiscoConservador implements EstrategiaRisco {
    @Override
    public double calcularRisco(Cliente cliente) {
        return cliente.getPatrimonio() * 0.2 + cliente.getIdade() * 0.05;
    }
}
