public class Caminhao extends Veiculo {
    private double capacidadeToneladas;

    public Caminhao(String placa, String marca, String modelo, int ano, double capacidadeToneladas) {
        super(placa, marca, modelo, ano);
        this.capacidadeToneladas = capacidadeToneladas;
    }

    public double getCapacidadeToneladas() { return capacidadeToneladas; }
    public void setCapacidadeToneladas(double capacidadeToneladas) { this.capacidadeToneladas = capacidadeToneladas; }

    @Override
    public String getTipo() { return "Caminhao"; }

    @Override
    public String getDetalhes() { return capacidadeToneladas + " t de carga"; }

    // Simplificacao: exige categoria C, D ou E.
    @Override
    public boolean aceitaCategoria(String c) {
        return c.endsWith("C") || c.endsWith("D") || c.endsWith("E");
    }
}
