package Projeto;


public class ContaCorrente extends ContaBancaria {    //Singularidades da conta corrente//
    private double taxaManutencao;

    public ContaCorrente(int numeroConta, double saldoInicial, double taxaManutencao) {
        this.taxaManutencao = taxaManutencao;

    }

    public void aplicarTaxaManutencao() {            //Calculo da taxa de manutençao//
        saldo -= taxaManutencao;
    }
}