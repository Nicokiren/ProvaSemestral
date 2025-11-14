package segundaquestao;

public class Cliente {
    private double patrimonio;
    private int idade;

    public Cliente(double patrimonio, int idade) {
        this.patrimonio = patrimonio;
        this.idade = idade;
    }

    public double getPatrimonio() { return patrimonio; }
    public int getIdade() { return idade; }
}
