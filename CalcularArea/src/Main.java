package Tarefas01;     //Calculo da area de diferentes figuras geometricas
import java.util.Scanner;

// Classe de controle para instanciar a classe Area e chamar os métodos
public class Main {
    public static void main(String[] args) {
        Area area = new Area();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Lado do quadrado: ");
        double ladoQuadrado = scanner.nextDouble();

        System.out.println("Base do Retangulo: ");
        double baseRetangulo = scanner.nextDouble();

        System.out.println("Altura do Retangulo: ");
        double alturaRetangulo = scanner.nextDouble();

        System.out.println("Base maior do Trapezio: ");
        double baseMaiorTrapezio = scanner.nextDouble();

        System.out.println("Base menor do Trapezio: ");
        double baseMenorTrapezio = scanner.nextDouble();

        System.out.println("Altura do Trapezio: ");
        double alturaTrapezio = scanner.nextDouble();

        System.out.println("Área do quadrado: " + area.quadrado(ladoQuadrado));
        System.out.println("Área do retângulo: " + area.retangulo(baseRetangulo, alturaRetangulo));
        System.out.println("Área do trapézio: " + area.trapezio(baseMaiorTrapezio, baseMenorTrapezio, alturaTrapezio));
    }
}