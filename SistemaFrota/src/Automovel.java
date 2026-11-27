public class Automovel extends Veiculo {
    private int quantidadePortas;

    public Automovel(String placa, String marca, String modelo, int ano, int quantidadePortas) {
        super(placa, marca, modelo, ano);
        this.quantidadePortas = quantidadePortas;
    }

    public int getQuantidadePortas() { return quantidadePortas; }
    public void setQuantidadePortas(int quantidadePortas) { this.quantidadePortas = quantidadePortas; }

    @Override
    public String getTipo() { return "Automovel"; }

    @Override
    public String getDetalhes() { return quantidadePortas + " portas"; }

    @Override
    public boolean aceitaCategoria(String c) {
        return c.endsWith("B") || c.endsWith("C") || c.endsWith("D") || c.endsWith("E");
    }
}
