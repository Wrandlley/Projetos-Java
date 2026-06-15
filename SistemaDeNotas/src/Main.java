package Tarefas02;
import javax.swing.JOptionPane;     //Avaliação nota aluno


public class Main {
    public static void main(String[] args) {
        while(true) {
            
        String notaString = JOptionPane.showInputDialog("Digite a nota do aluno:");
        double nota = Double.parseDouble(notaString);
        Aluno aluno = new Aluno(nota);
        aluno.avaliar();
        
        }
    }
}