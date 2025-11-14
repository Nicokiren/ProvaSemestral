package segundaquestao;

public class RiscoModerado implements EstrategiaRisco {
    @Override
    public double calcularRisco(Cliente cliente) {
        return cliente.getPatrimonio() * 0.5 + cliente.getIdade() * 0.1;
    }
}
