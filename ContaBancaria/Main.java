package Projeto;
import java.util.*;

public class Main {                                                                                       //Programa principal//
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ContaPoupanca cp = new ContaPoupanca(123, 0.0, 0.005);
        ContaCorrente cc = new ContaCorrente(456, 0.0, 0.002);
        while (true) {                                                                                   //Rodando o painel principal com estrutura de
            System.out.println("========= /// ========\nBem Vindo!\n========= /// ========" );           //repretição While.//
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Depositar.");
            System.out.println("2 - Sacar.");
            System.out.println("3 - Saldo.");
            System.out.println("0 - Sair.");

            int escolha = scanner.nextInt();
            scanner.nextLine();                                                                          //Onde ler o que o usuario deseja realizar//

            switch (escolha) {                                                                          //Estrutura que roda de acordo com a opçao
                case 1:                                                                                 //escolhida pelo usuario perguntando tambem
                    System.out.println("=======///=======");                                            //o tipo de conta que ele desejar realizar a ação./
                    System.out.println("Digite o numero de acordo com a conta que deseja depositar:");
                    System.out.println("1 - Conta corrente\n2 - Conta poupança");
                    int esc = scanner.nextInt();
                    scanner.nextLine();
                    switch (esc) {
                        case 1:
                            cc.depositar();                                                              //Realiza o deposito na conta corrente//
                            break;
                        case 2:
                            cp.depositar();                                                              //Realiza o deposito na conta poupança e aplica o 
                            cp.calcularJuros();                                                          //juros.//
                            break;
                        default:
                            System.out.println("Ação invalida!");
                            break;
                    }
                    break;
                case 2:
                    System.out.println("Digite o numero de acordo com a conta que deseja sacar:");
                    System.out.println("1 - Conta corrente\n2 - Conta poupança");
                    int esco = scanner.nextInt();
                    scanner.nextLine();
                    switch (esco) {
                        case 1:
                            cc.sacar();                                                                   //Realiza o saque na conta corrente aplicando
                            cc.aplicarTaxaManutencao();                                                   //taxa de manutenção da conta.//
                            break;
                        case 2 :
                            cp.sacar();                                                                   //Realiza saque da conta poupança.//
                            break;
                        default:
                            System.out.println("Ação invalida!");
                            break;
                    }
                    break;
                case 3:
                    System.out.println("======= SALDOS DAS CONTAS =======");                              //Mostra o saldo de ambas contas.//
                    System.out.println("Conta Corrente: R$" + cc.obterSaldo());
                    System.out.println("Conta Poupança: R$" + cp.obterSaldo());
                    break;

                case 0:
                System.out.println("Saindo do programa...");                                              //Sair do programa.//
                System.exit(escolha);
                
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
        }
    } 
}