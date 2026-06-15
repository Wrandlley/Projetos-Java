import java.io.*;
import java.util.*;

public class AgendaEletronica {
    private static final String NOME_ARQUIVO = "agenda.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Inserir novo evento");
            System.out.println("2 - Listar eventos");
            System.out.println("3 - Sair");

            int escolha = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer do teclado

            switch (escolha) {
                case 1:
                    inserirEvento();
                    break;
                case 2:
                    listarEventos();
                    break;
                case 3:
                    System.out.println("Saindo do programa...");
                    System.exit(0);
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static void inserirEvento() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do evento: ");
        String nomeEvento = scanner.nextLine();

        System.out.print("Digite a data de início do evento (dd/mm/aaaa): ");
        String dataInicio = scanner.nextLine();

        System.out.print("Digite a duração do evento: ");
        String duracao = scanner.nextLine();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(NOME_ARQUIVO, true))) {
            writer.write(nomeEvento + ";" + dataInicio + ";" + duracao);
            writer.newLine();
            System.out.println("Evento inserido com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao inserir evento: " + e.getMessage());
        }
    }

    private static void listarEventos() {
        try (BufferedReader reader = new BufferedReader(new FileReader(NOME_ARQUIVO))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 3) {
                    String nomeEvento = partes[0];
                    String dataInicio = partes[1];
                    String duracao = partes[2];

                    System.out.println("\nTitulo: " + nomeEvento);
                    System.out.println("Data de inicio: " + dataInicio);
                    System.out.println("Duração: " + duracao);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao listar eventos: " + e.getMessage());
        }
    }
}