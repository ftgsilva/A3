// Regras de negocio e armazenamento em vetores e matriz. Nao usa o console.
public class GestorFrota {
    public static final int MAX_VEICULOS = 100;
    public static final int MAX_MOTORISTAS = 100;
    public static final int MAX_MULTAS = 500;

    private static final int COL_MOTORISTA = 0;
    private static final int COL_VEICULO = 1;

    // Vetores. O de veiculos guarda qualquer subclasse (polimorfismo).
    private Veiculo[] veiculos = new Veiculo[MAX_VEICULOS];
    private Motorista[] motoristas = new Motorista[MAX_MOTORISTAS];
    private Multa[] multas = new Multa[MAX_MULTAS];

    // Matriz de relacionamento: a linha i se refere a multas[i];
    // as colunas guardam a posicao do motorista e a posicao do veiculo.
    private int[][] relacao = new int[MAX_MULTAS][2];

    private int totalVeiculos;
    private int totalMotoristas;
    private int totalMultas;

    public int getTotalVeiculos() { return totalVeiculos; }
    public int getTotalMotoristas() { return totalMotoristas; }
    public int getTotalMultas() { return totalMultas; }

    public Veiculo getVeiculo(int i) { return veiculos[i]; }
    public Motorista getMotorista(int i) { return motoristas[i]; }
    public Multa getMulta(int i) { return multas[i]; }

    public int getIndiceMotoristaDaMulta(int i) { return relacao[i][COL_MOTORISTA]; }
    public int getIndiceVeiculoDaMulta(int i) { return relacao[i][COL_VEICULO]; }

    // Retorna a posicao no vetor, ou -1 se nao encontrar.
    public int buscarVeiculo(String placa) {
        for (int i = 0; i < totalVeiculos; i++) {
            if (veiculos[i].getPlaca().equalsIgnoreCase(placa)) {
                return i;
            }
        }
        return -1;
    }

    public int buscarMotorista(String cnh) {
        for (int i = 0; i < totalMotoristas; i++) {
            if (motoristas[i].getCnh().equals(cnh)) {
                return i;
            }
        }
        return -1;
    }

    public boolean cadastrarVeiculo(Veiculo veiculo) {
        if (totalVeiculos == MAX_VEICULOS || buscarVeiculo(veiculo.getPlaca()) >= 0) {
            return false;
        }
        veiculos[totalVeiculos++] = veiculo;
        return true;
    }

    public boolean cadastrarMotorista(Motorista motorista) {
        if (totalMotoristas == MAX_MOTORISTAS || buscarMotorista(motorista.getCnh()) >= 0) {
            return false;
        }
        motoristas[totalMotoristas++] = motorista;
        return true;
    }

    public boolean registrarMulta(Multa multa, int indiceMotorista, int indiceVeiculo) {
        if (totalMultas == MAX_MULTAS
                || indiceMotorista < 0 || indiceMotorista >= totalMotoristas
                || indiceVeiculo < 0 || indiceVeiculo >= totalVeiculos) {
            return false;
        }
        multas[totalMultas] = multa;
        relacao[totalMultas][COL_MOTORISTA] = indiceMotorista;
        relacao[totalMultas][COL_VEICULO] = indiceVeiculo;
        totalMultas++;
        return true;
    }

    // Matriz resumo: quantidade de multas de cada motorista (linha) em cada veiculo (coluna).
    public int[][] gerarQuadroMultas() {
        int[][] quadro = new int[totalMotoristas][totalVeiculos];
        for (int i = 0; i < totalMultas; i++) {
            quadro[relacao[i][COL_MOTORISTA]][relacao[i][COL_VEICULO]]++;
        }
        return quadro;
    }
}
