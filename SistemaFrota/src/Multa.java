import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Dados da infracao. O vinculo com motorista e veiculo fica na matriz do GestorFrota.
public class Multa {
    private LocalDate data;
    private String descricao;
    private double valor;
    private int pontos;

    public Multa(LocalDate data, String descricao, double valor, int pontos) {
        this.data = data;
        this.descricao = descricao;
        this.valor = valor;
        this.pontos = pontos;
    }

    public LocalDate getData() { return data; }
    public String getDescricao() { return descricao; }
    public double getValor() { return valor; }
    public int getPontos() { return pontos; }

    public void setData(LocalDate data) { this.data = data; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setValor(double valor) { this.valor = valor; }
    public void setPontos(int pontos) { this.pontos = pontos; }

    @Override
    public String toString() {
        return data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                + " | " + descricao + " | R$ " + String.format("%.2f", valor)
                + " | " + pontos + " pontos";
    }
}
