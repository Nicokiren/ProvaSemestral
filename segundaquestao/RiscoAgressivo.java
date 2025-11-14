package segundaquestao;

public class RiscoAgressivo implements EstrategiaRisco {
    @Override
    public double calcularRisco(Cliente cliente) {
        return cliente.getPatrimonio() * 0.8 + cliente.getIdade() * 0.2;
    }
}
