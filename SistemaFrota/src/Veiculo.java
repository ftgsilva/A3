// Superclasse abstrata: reune o que todo veiculo tem em comum.
public abstract class Veiculo {
    private String placa;
    private String marca;
    private String modelo;
    private int ano;

    public Veiculo(String placa, String marca, String modelo, int ano) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public String getPlaca() { return placa; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAno() { return ano; }

    public void setPlaca(String placa) { this.placa = placa; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setAno(int ano) { this.ano = ano; }

    // Metodos abstratos: cada subclasse responde do seu jeito (polimorfismo).
    public abstract String getTipo();
    public abstract String getDetalhes();
    public abstract boolean aceitaCategoria(String categoriaCnh);

    @Override
    public String toString() {
        return "[" + getTipo() + "] " + placa + " - " + marca + " " + modelo
                + " (" + ano + ") | " + getDetalhes();
    }
}
