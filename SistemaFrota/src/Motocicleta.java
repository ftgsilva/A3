public class Motocicleta extends Veiculo {
    private int cilindradas;

    public Motocicleta(String placa, String marca, String modelo, int ano, int cilindradas) {
        super(placa, marca, modelo, ano);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() { return cilindradas; }
    public void setCilindradas(int cilindradas) { this.cilindradas = cilindradas; }

    @Override
    public String getTipo() { return "Motocicleta"; }

    @Override
    public String getDetalhes() { return cilindradas + " cc"; }

    @Override
    public boolean aceitaCategoria(String c) {
        return c.startsWith("A");
    }
}
