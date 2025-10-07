package urna; // classe com toda a lógica da urna eletrônica

import java.util.Scanner;
import enums.Cargo;
import interfaces.Apuravel;
import models.Candidato;
import models.Item; //uso do record para saída imutável

public class Urna implements Apuravel { // classe que implementa a interface Apuravel
    private Candidato[] prefeitos = new Candidato[3];
    private Candidato[] vereadores = new Candidato[6];
    private Item[] historico = new Item[100];
    private int indiceHistorico = 0;

    public void carregarCandidatos() { //array de candidatos
        if (prefeitos[0] != null) return;

        prefeitos[0] = new Candidato("Karla Perez", 10, Cargo.PREFEITO);
        prefeitos[1] = new Candidato("Grávida de Taubaté", 20, Cargo.PREFEITO);
        prefeitos[2] = new Candidato("Dudu Nobre", 30, Cargo.PREFEITO);

        vereadores[0] = new Candidato("Dunga", 11, Cargo.VEREADOR);
        vereadores[1] = new Candidato("Eimael", 12, Cargo.VEREADOR);
        vereadores[2] = new Candidato("Filó", 21, Cargo.VEREADOR);
        vereadores[3] = new Candidato("Falcão", 22, Cargo.VEREADOR);
        vereadores[4] = new Candidato("Hilda", 31, Cargo.VEREADOR);
        vereadores[5] = new Candidato("Ivete", 32, Cargo.VEREADOR);
    }

    public void iniciarVotacao(Scanner scanner) {// uso de text blocks para instruções
        final String instrucoes = """ 
            ===============================================
                    SISTEMA DE VOTAÇÃO ELETRÔNICA:
            ===============================================
            Instruções:

            * Escolha o cargo para iniciar a votação *
            - Digite:
                        1 para PREFEITO 
                        2 para VEREADOR
            """;
        System.out.println(instrucoes);

        while (true) {
            System.out.print("Escolha o cargo (1-PREFEITO, 2-VEREADOR): ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equalsIgnoreCase("FIM")) {
                System.out.println("""
                    ===============================================
                          DESEJA ENCERRAR O SISTEMA DE VOTAÇÃO?
                    ===============================================
                    - encerra a votação
                    - mostra última apuração
                    - limpa os votos para uma nova eleição
                """);
                System.out.print("Confirma o encerramento do programa? (S/N): ");
                String confirma = scanner.nextLine().trim();
                if (confirma.equalsIgnoreCase("S")) {
                    apurar(Cargo.PREFEITO);
                    apurar(Cargo.VEREADOR);
                    limparVotacao();
                    System.out.println("Sistema de votação finalizado.\n");
                    break;
                } else {
                    System.out.println("Encerramento cancelado. Retornando ao menu...\n");
                    continue;
                }
            }

            if (entrada.equalsIgnoreCase("APURAR")) {
                apurar(Cargo.PREFEITO);
                apurar(Cargo.VEREADOR);
                continue;
            }
            
            Cargo cargo = escolherCargo(entrada);
            if (cargo == null) {
                System.out.println("Entrada inválida. Tente novamente.\n");
                continue;
            }

            exibirCandidatos(cargo);
            Object[] voto = votarComNumerosEspeciais(scanner, cargo);
            String tipo = (String) voto[0];
            Candidato escolhido = (Candidato) voto[1];

            if (tipo.equals("DESISTIR")) {
                System.out.println("Voto cancelado pelo eleitor. Retornando ao menu principal...\n");
                continue;
            }
            
            if (tipo.equals("FIM")) {
                System.out.print("Deseja encerrar o sistema? (S/N): ");
                String confirma = scanner.nextLine().trim();
                if (confirma.equalsIgnoreCase("S")) {
                    apurar(Cargo.PREFEITO);
                    apurar(Cargo.VEREADOR);
                    limparVotacao();
                    System.out.println("Sistema de votação finalizado.\n");
                    break;
                } else {
                    System.out.println("Retornando ao menu...\n");
                    continue;
                }
            }

            System.out.println("\nVocê escolheu: " + 
                (tipo.equals("CANDIDATO") ? "Voto para " + escolhido.getNome() : "Voto " + tipo));
            System.out.print("Confirma seu voto? (S/N): ");
            String confirmacao = scanner.nextLine().trim();

            if (confirmacao.equalsIgnoreCase("N")) {
                System.out.println("Reiniciando seu voto\n");
                continue;
            }

            if (tipo.equals("BRANCO")) {
                registrarBranco(cargo);
            } else if (tipo.equals("NULO")) {
                registrarNulo(cargo);
            } else {
                escolhido.adicionarVoto();
            }

            System.out.println("Voto confirmado. Votação encerrada!\n");
            apurar(cargo);
            System.out.println("Tecle ENTER para o próximo eleitor...");
            scanner.nextLine();
        }
    }

    public Cargo escolherCargo(String entrada) {
        return switch (entrada) { //uso de switch expression
            case "1" -> Cargo.PREFEITO;
            case "2" -> Cargo.VEREADOR;
            default -> null;
        };
    }

    private Candidato[] getArrayPorCargo(Cargo cargo) {
        return cargo == Cargo.PREFEITO ? prefeitos : vereadores;
    }

    private Candidato buscarPorNumero(int numero, Cargo cargo) {
        for (Candidato c : getArrayPorCargo(cargo)) {
            if (c.getNumero() == numero) return c;
        }
        return null;
    }

    public void exibirCandidatos(Cargo cargo) {
        System.out.println("Candidatos para " + cargo + ":");
        for (Candidato c : getArrayPorCargo(cargo)) {
            System.out.printf("Nº %02d - %s\n", c.getNumero(), c.getNome());
        }
        System.out.println("Nº 0 - Voto em BRANCO");
        System.out.println("Nº 99 - Voto NULO");
        System.out.println("Você pode digitar DESISTIR para sair sem votar");
    }

    public Object[] votarComNumerosEspeciais(Scanner scanner, Cargo cargo) {
        while (true) {
            System.out.println("Digite o número do candidato para " + cargo + ":");
            System.out.print("> ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equalsIgnoreCase("FIM")) {
                return new Object[] { "FIM", null, cargo };
            }

            if (entrada.equalsIgnoreCase("DESISTIR")) {
                return new Object[] { "DESISTIR", null, cargo };
            }

            int numero;
            try {
                numero = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.err.println("Entrada inválida. Digite apenas números.\n");
                exibirCandidatos(cargo);
                continue;
            }

            if (numero == 0) {
                return new Object[] { "BRANCO", null, cargo };
            } else if (numero == 99) {
                return new Object[] { "NULO", null, cargo };
            } else {
                Candidato escolhido = buscarPorNumero(numero, cargo);
                if (escolhido != null) {
                    return new Object[] { "CANDIDATO", escolhido, cargo };
                } else {
                    System.err.println("Número inválido para o cargo " + cargo + ". Tente novamente.\n");
                    exibirCandidatos(cargo);
                }
            }
        }
    }

    public void registrarBranco(Cargo cargo) {
        historico[indiceHistorico++] = new Item("BRANCO", 0, 1, 0.0, 0.0, cargo);
    }

    public void registrarNulo(Cargo cargo) {
        historico[indiceHistorico++] = new Item("NULO", 99, 1, 0.0, 0.0, cargo);
    }

    @Override //determina o comportamento do método apurar da interface Apuravel
    public void apurar(Cargo cargo) { //método de apuração dos votos
        Candidato[] candidatos = getArrayPorCargo(cargo);
        int votosValidos = 0, votosBrancos = 0, votosNulos = 0;

    for (Candidato c : candidatos) {
    votosValidos += c.getVotos();
    }

    for (int i = 0; i < indiceHistorico; i++) {
        Item item = historico[i];
        if (item.cargo() == cargo) {
            if (item.nome().equals("BRANCO")) votosBrancos += item.votos();
            if (item.nome().equals("NULO")) votosNulos += item.votos();
        }
    }

    int totalVotos = votosValidos + votosBrancos + votosNulos;
        System.out.println("\nApuração para " + cargo + ":");
        for (Candidato c : candidatos) {
            double percValidos = votosValidos == 0 ? 0 : (c.getVotos() * 100.0 / votosValidos);
            double percTotal = totalVotos == 0 ? 0 : (c.getVotos() * 100.0 / totalVotos);
            System.out.printf("- %s: %d votos (%.2f%% válidos, %.2f%% total)\n",
                    c.getNome(), c.getVotos(), percValidos, percTotal);
        }

        double percBranco = totalVotos == 0 ? 0 : (votosBrancos * 100.0 / totalVotos);
        double percNulo = totalVotos == 0 ? 0 : (votosNulos * 100.0 / totalVotos);

        System.out.printf("- BRANCO: %d votos (%.2f%% total)\n", votosBrancos, percBranco);
        System.out.printf("- NULO: %d votos (%.2f%% total)\n\n", votosNulos, percNulo);
    }

    public void limparVotacao() {
        for (Candidato c : prefeitos) c.zerarVotos();
        for (Candidato c : vereadores) c.zerarVotos();
        historico = new Item[100];
        indiceHistorico = 0;
    }
}