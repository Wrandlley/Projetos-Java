package SistemaDeVendas;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Criar um objeto da classe Scanner
        Scanner scanner = new Scanner(System.in);

        // Criar um objeto da classe Venda
        Venda venda = new Venda();

        // Definir os atributos
        venda.setNome("*WR Street*");
        venda.setEndereco("Rua Antonio de Paula Ramos, 6");

        // Criar uma lista de produtos com preços
        Map<String, Double> produtos = new HashMap<>();
        produtos.put("Camisa Street\n R$250,00", 250.0);
        produtos.put("Bag WR Street\n R$200,00", 200.0);
        produtos.put("Calça cargo WR Street\n R$300,00", 300.0);
        produtos.put("Bermuda Wr Street\n R$150,00", 150.0);

        // Lista para armazenar os produtos escolhidos
        Map<String, Double> produtosEscolhidos = new HashMap<>();

        String continuar = "s";
        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("Selecione um produto:");
            int i = 1;
            for (String produto : produtos.keySet()) {
                System.out.println("==============////==============");
                System.out.println(i + ". " + produto);
                i++;
            }
            int escolha = scanner.nextInt();
            scanner.nextLine(); // Consumir a linha restante

            String produtoEscolhido = (String) produtos.keySet().toArray()[escolha - 1];
            produtosEscolhidos.put(produtoEscolhido, produtos.get(produtoEscolhido));

            System.out.println("==============////==============");
            System.out.println("Deseja adicionar mais um produto? (s/n)");
            System.out.println("==============////==============");
            continuar = scanner.nextLine();
        }

        double total = 0;
        for (double preco : produtosEscolhidos.values()) {
            total += preco;
        }
        venda.setPreco(total);

        System.out.println("Digite o desconto a ser aplicado (em porcentagem):");
        double desconto = scanner.nextDouble();

        // Aplicar um desconto
        venda.aplicarDesconto(desconto);

        // Imprimir os detalhes
        System.out.println("==============////==============");
        System.out.println("Nome da loja: " + venda.getNome());
        System.out.println("Endereço da loja: " + venda.getEndereco());
        System.out.println("Produto vendido: " + produtosEscolhidos.keySet());
        System.out.println("Preço após desconto: " + venda.getPreco());
        System.out.println("==============////==============");

        // Fechar o scanner
        scanner.close();
    }
}