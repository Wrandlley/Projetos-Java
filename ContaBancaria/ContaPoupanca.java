package Projeto;

public class ContaPoupanca extends ContaBancaria {         //Singularidades da conta poupança//
    private double taxaJuros;

    public ContaPoupanca(int numeroConta, double saldoInicial, double taxaJuros) {
        this.taxaJuros = taxaJuros;
    }

    public void calcularJuros() {                        //Calculo de juros//
        saldo -= (saldo * taxaJuros) / 100;
    }
}