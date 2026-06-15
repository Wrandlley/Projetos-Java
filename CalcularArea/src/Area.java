package Tarefas01;

// Classe Area com os métodos para calcular a área das figuras
public class Area {
    public double quadrado(double lado) {
        return lado * lado;
    }

    public double retangulo(double base, double altura) {
        return base * altura;
    }

    public double trapezio(double baseMaior, double baseMenor, double altura) {
        return ((baseMaior + baseMenor) * altura) / 2;
    }
}