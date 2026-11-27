# RotaLeste Entregas - Gestao de Frota e Multas (A3)

Contexto (ficticio): empresa de entregas que precisa controlar seus veiculos
(automoveis, motocicletas e caminhoes), motoristas e multas.

## Como executar (JDK 11 ou superior; abrir a pasta no VS Code)
    javac *.java
    java Main

## Onde esta cada requisito do edital
| Requisito | Onde |
|---|---|
| Cadastro de veiculos, motoristas e multas | Main (opcoes 1 a 3), GestorFrota |
| Consultas | Main (opcoes 4 a 9) |
| Classes e objetos | todas as classes |
| Encapsulamento | atributos private, acesso por metodos |
| Vetores | Veiculo[], Motorista[] e Multa[] em GestorFrota |
| Matriz | relacao[multa][motorista, veiculo] e quadro motorista x veiculo |
| Heranca | Automovel, Motocicleta e Caminhao estendem Veiculo |
| Polimorfismo | getTipo, getDetalhes e aceitaCategoria sobrescritos |
| Menu em modo texto com Scanner | Main |

## Limitacoes
- Os dados ficam em memoria e se perdem ao encerrar.
- A validacao da CNH confere apenas se ha 11 digitos.
- A regra de categoria por tipo de veiculo e simplificada.
- O total de pontos soma todo o historico, sem a regra de validade.
- Capacidade fixa: 100 veiculos, 100 motoristas e 500 multas.
- Nao ha edicao nem exclusao de registros.
