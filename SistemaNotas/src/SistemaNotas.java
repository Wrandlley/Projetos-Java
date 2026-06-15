import java.util.Scanner;

public class SistemaNotas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //entrada do nome do aluno
        System.out.print("Digite o nome do aluno: ");
        String nomeAluno = scanner.nextLine();

        //entrada da nota
        double[] notas = new double[3];
        for (int i = 0; i < 3; i++) {
            do {
                System.out.print("Digite a nota da primeira prova: " );
                notas[i] = scanner.nextDouble();

                //verificar se a nota esta no intervalo de 0 a 10
                if (notas[i] < 0 || notas[i] > 10) {
                    System.out.println("Nota invalida. Por favor, digite novamente.");
                }
            } while (notas[i] < 0 || notas[i] > 10);
        }

        //calcula a soma das notas
        double somaNotas = notas[0] + notas[1] + notas[2];

        //verificar a situação do aluno
        System.out.println("\nResultados: ");
        System.out.println("Nome do aluno: " + nomeAluno);
        System.out.println("Soma das notas: " + somaNotas);
        if (somaNotas >= 18) {
            System.out.println("Aprovado.");
        } else if (somaNotas >= 15) {
            System.out.println("Recuperação final.");
        } else {
            System.out.println("Reprovado.");
        }
        scanner.close();
    }
}
