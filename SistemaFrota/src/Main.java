import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class Main {
    private static final Scanner entrada = new Scanner(System.in);
    private static final GestorFrota gestor = new GestorFrota();
    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    public static void main(String[] args) {
        System.out.println("=== RotaLeste Entregas - Gestao de Frota e Multas ===");
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Opcao: ", 0, 9);
            switch (opcao) {
                case 1: cadastrarVeiculo(); break;
                case 2: cadastrarMotorista(); break;
                case 3: registrarMulta(); break;
                case 4: listarVeiculos(); break;
                case 5: listarMotoristas(); break;
                case 6: listarTodasMultas(); break;
                case 7: consultarPorVeiculo(); break;
                case 8: consultarPorMotorista(); break;
                case 9: exibirQuadro(); break;
                default: System.out.println("Sistema encerrado.");
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("1 - Cadastrar veiculo");
        System.out.println("2 - Cadastrar motorista");
        System.out.println("3 - Registrar multa");
        System.out.println("4 - Listar veiculos");
        System.out.println("5 - Listar motoristas");
        System.out.println("6 - Listar todas as multas");
        System.out.println("7 - Consultar multas por veiculo");
        System.out.println("8 - Consultar multas e pontos por motorista");
        System.out.println("9 - Quadro de multas (motorista x veiculo)");
        System.out.println("0 - Sair");
    }

    // ---------- Cadastros ----------

    private static void cadastrarVeiculo() {
        if (gestor.getTotalVeiculos() == GestorFrota.MAX_VEICULOS) {
            System.out.println("Limite de veiculos atingido.");
            return;
        }
        int tipo = lerInteiro("Tipo (1-Automovel, 2-Motocicleta, 3-Caminhao): ", 1, 3);
        String placa = lerPlaca();
        if (gestor.buscarVeiculo(placa) >= 0) {
            System.out.println("Erro: ja existe um veiculo com essa placa.");
            return;
        }
        String marca = lerTexto("Marca: ");
        String modelo = lerTexto("Modelo: ");
        int ano = lerInteiro("Ano: ", 1950, LocalDate.now().getYear() + 1);

        Veiculo veiculo;
        if (tipo == 1) {
            veiculo = new Automovel(placa, marca, modelo, ano,
                    lerInteiro("Quantidade de portas: ", 2, 5));
        } else if (tipo == 2) {
            veiculo = new Motocicleta(placa, marca, modelo, ano,
                    lerInteiro("Cilindradas: ", 50, 2500));
        } else {
            veiculo = new Caminhao(placa, marca, modelo, ano,
                    lerDecimal("Capacidade em toneladas: "));
        }
        gestor.cadastrarVeiculo(veiculo);
        System.out.println("Veiculo cadastrado com sucesso.");
    }

    private static void cadastrarMotorista() {
        if (gestor.getTotalMotoristas() == GestorFrota.MAX_MOTORISTAS) {
            System.out.println("Limite de motoristas atingido.");
            return;
        }
        String cnh = lerCnh();
        if (gestor.buscarMotorista(cnh) >= 0) {
            System.out.println("Erro: ja existe um motorista com essa CNH.");
            return;
        }
        String nome = lerTexto("Nome: ");
        String categoria = lerCategoria();
        gestor.cadastrarMotorista(new Motorista(nome, cnh, categoria));
        System.out.println("Motorista cadastrado com sucesso.");
    }

    private static void registrarMulta() {
        if (gestor.getTotalVeiculos() == 0 || gestor.getTotalMotoristas() == 0) {
            System.out.println("Cadastre ao menos um veiculo e um motorista antes.");
            return;
        }
        if (gestor.getTotalMultas() == GestorFrota.MAX_MULTAS) {
            System.out.println("Limite de multas atingido.");
            return;
        }
        int v = gestor.buscarVeiculo(lerPlaca());
        if (v < 0) {
            System.out.println("Erro: veiculo nao encontrado.");
            return;
        }
        int m = gestor.buscarMotorista(lerCnh());
        if (m < 0) {
            System.out.println("Erro: motorista nao encontrado.");
            return;
        }
        // A infracao e registrada mesmo assim, pois pode ter ocorrido de fato.
        String categoria = gestor.getMotorista(m).getCategoria();
        if (!gestor.getVeiculo(v).aceitaCategoria(categoria)) {
            System.out.println("Atencao: a categoria " + categoria
                    + " nao habilita para este tipo de veiculo ("
                    + gestor.getVeiculo(v).getTipo() + ").");
        }
        LocalDate data = lerData();
        String descricao = lerTexto("Descricao da infracao: ");
        double valor = lerDecimal("Valor (R$): ");
        int pontos = lerPontos();
        gestor.registrarMulta(new Multa(data, descricao, valor, pontos), m, v);
        System.out.println("Multa registrada com sucesso.");
    }

    // ---------- Consultas ----------

    private static void listarVeiculos() {
        if (gestor.getTotalVeiculos() == 0) {
            System.out.println("Nenhum veiculo cadastrado.");
        }
        for (int i = 0; i < gestor.getTotalVeiculos(); i++) {
            System.out.println(gestor.getVeiculo(i));
        }
    }

    private static void listarMotoristas() {
        if (gestor.getTotalMotoristas() == 0) {
            System.out.println("Nenhum motorista cadastrado.");
        }
        for (int i = 0; i < gestor.getTotalMotoristas(); i++) {
            System.out.println(gestor.getMotorista(i));
        }
    }

    private static void listarTodasMultas() {
        listarMultas(-1, -1);
    }

    private static void consultarPorVeiculo() {
        int v = gestor.buscarVeiculo(lerPlaca());
        if (v < 0) {
            System.out.println("Veiculo nao encontrado.");
            return;
        }
        System.out.println(gestor.getVeiculo(v));
        listarMultas(-1, v);
    }

    private static void consultarPorMotorista() {
        int m = gestor.buscarMotorista(lerCnh());
        if (m < 0) {
            System.out.println("Motorista nao encontrado.");
            return;
        }
        System.out.println(gestor.getMotorista(m));
        int totalPontos = listarMultas(m, -1);
        // Soma de todo o historico; nao aplica a regra legal de 12 meses.
        System.out.println("Total de pontos no historico: " + totalPontos);
    }

    // Filtra pela posicao do motorista e/ou veiculo (-1 = todos). Retorna a soma dos pontos.
    private static int listarMultas(int filtroMotorista, int filtroVeiculo) {
        int quantidade = 0;
        int pontos = 0;
        double total = 0;
        for (int i = 0; i < gestor.getTotalMultas(); i++) {
            int m = gestor.getIndiceMotoristaDaMulta(i);
            int v = gestor.getIndiceVeiculoDaMulta(i);
            if ((filtroMotorista == -1 || filtroMotorista == m)
                    && (filtroVeiculo == -1 || filtroVeiculo == v)) {
                Multa multa = gestor.getMulta(i);
                System.out.println(gestor.getVeiculo(v).getPlaca() + " | "
                        + gestor.getMotorista(m).getNome() + " | " + multa);
                quantidade++;
                pontos += multa.getPontos();
                total += multa.getValor();
            }
        }
        if (quantidade == 0) {
            System.out.println("Nenhuma multa encontrada.");
        }
        System.out.printf("Quantidade: %d | Valor total: R$ %.2f%n", quantidade, total);
        return pontos;
    }

    private static void exibirQuadro() {
        if (gestor.getTotalMotoristas() == 0 || gestor.getTotalVeiculos() == 0) {
            System.out.println("Cadastre ao menos um veiculo e um motorista antes.");
            return;
        }
        int[][] quadro = gestor.gerarQuadroMultas();
        System.out.printf("%-20s", "Motorista");
        for (int v = 0; v < gestor.getTotalVeiculos(); v++) {
            System.out.printf("%10s", gestor.getVeiculo(v).getPlaca());
        }
        System.out.println();
        for (int m = 0; m < quadro.length; m++) {
            System.out.printf("%-20.19s", gestor.getMotorista(m).getNome());
            for (int v = 0; v < quadro[m].length; v++) {
                System.out.printf("%10d", quadro[m][v]);
            }
            System.out.println();
        }
    }

    // ---------- Leitura e validacao ----------

    private static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            if (!entrada.hasNextLine()) {
                System.out.println("\nEntrada encerrada.");
                System.exit(0);
            }
            String texto = entrada.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Campo obrigatorio.");
        }
    }

    private static int lerInteiro(String mensagem, int minimo, int maximo) {
        while (true) {
            try {
                int numero = Integer.parseInt(lerTexto(mensagem));
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem de erro abaixo
            }
            System.out.println("Digite um numero inteiro entre " + minimo + " e " + maximo + ".");
        }
    }

    private static double lerDecimal(String mensagem) {
        while (true) {
            String texto = lerTexto(mensagem).replace(',', '.');
            // Aceita apenas numeros simples, com ate duas casas decimais.
            if (texto.matches("\\d{1,9}(\\.\\d{1,2})?")) {
                double numero = Double.parseDouble(texto);
                if (numero > 0) {
                    return numero;
                }
            }
            System.out.println("Digite um numero positivo, sem separador de milhar (ex.: 195,23).");
        }
    }

    private static String lerPlaca() {
        while (true) {
            String placa = lerTexto("Placa (ABC1234 ou ABC1D23): ")
                    .toUpperCase().replace("-", "");
            if (placa.matches("[A-Z]{3}\\d[A-Z0-9]\\d{2}")) {
                return placa;
            }
            System.out.println("Placa invalida.");
        }
    }

    private static String lerCnh() {
        while (true) {
            String cnh = lerTexto("Numero da CNH (11 digitos): ");
            if (cnh.matches("\\d{11}")) {
                return cnh;
            }
            System.out.println("CNH invalida.");
        }
    }

    private static String lerCategoria() {
        while (true) {
            String categoria = lerTexto("Categoria (A, B, C, D, E, AB, AC, AD, AE): ").toUpperCase();
            if (categoria.matches("A|A?[BCDE]")) {
                return categoria;
            }
            System.out.println("Categoria invalida.");
        }
    }

    private static LocalDate lerData() {
        while (true) {
            try {
                LocalDate data = LocalDate.parse(lerTexto("Data (dd/mm/aaaa): "), FORMATO_DATA);
                if (!data.isAfter(LocalDate.now())) {
                    return data;
                }
                System.out.println("A data nao pode ser futura.");
            } catch (DateTimeParseException e) {
                System.out.println("Data invalida.");
            }
        }
    }

    private static int lerPontos() {
        while (true) {
            int pontos = lerInteiro("Pontos (3, 4, 5 ou 7): ", 3, 7);
            if (pontos != 6) {
                return pontos;
            }
            System.out.println("Valor de pontuacao invalido.");
        }
    }
}
