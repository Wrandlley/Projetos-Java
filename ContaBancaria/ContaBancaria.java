package Projeto;

import java.util.Scanner;                // Onde as operaçoes bancarias acontece//

public class ContaBancaria {
    protected int numeroConta;
    protected double saldo;

    public void depositar() {           // Processo de Depositar//
        Scanner scanner = new Scanner(System.in);
        System.out.println("=============//============");
        System.out.println("Digite o valor que deseja depositar: ");
        double valor = scanner.nextDouble();
        if (valor > 0) {
            saldo += valor;
            System.out.println("Deposito realizado com sucesso!");
            System.out.println("=============//============");
        } else {
            System.out.println("Ação invalida.");
            System.out.println("=============//============");
        } 
    }

    public void sacar() {               // Processo de sacar//
        Scanner scanner = new Scanner(System.in);
        System.out.println("=============//============");
        System.out.println("Digite o valor que deseja sacar: ");
        double valor = scanner.nextDouble();
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado com sucesso!");
            System.out.println("=============//============");
        } else {
            System.out.println("Ação Invalida.");
            System.out.println("=============//============");
        } 
    }

    public double obterSaldo() {        // Processo de mostrar o saldo//
        return saldo;
    }

}
