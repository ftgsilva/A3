public class Motorista {
    private String nome;
    private String cnh;
    private String categoria;

    public Motorista(String nome, String cnh, String categoria) {
        this.nome = nome;
        this.cnh = cnh;
        this.categoria = categoria;
    }

    public String getNome() { return nome; }
    public String getCnh() { return cnh; }
    public String getCategoria() { return categoria; }

    public void setNome(String nome) { this.nome = nome; }
    public void setCnh(String cnh) { this.cnh = cnh; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return nome + " | CNH: " + cnh + " | Categoria: " + categoria;
    }
}
