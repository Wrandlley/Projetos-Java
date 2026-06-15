package Tarefas02;

import javax.swing.JOptionPane;


public class Aluno implements Avaliacao {
    private double nota;

    public Aluno(double nota) {
        this.nota = nota;
    }

    public void avaliar() {
        String mensagem;
        if (nota >= 9) {
            mensagem = EXCELENTE;
        } else if (nota >= 7) {
            mensagem = SATISFATORIO;
        } else {
            mensagem = INSATISFATORIO;
        }
        JOptionPane.showMessageDialog(null, mensagem);
    }
}
