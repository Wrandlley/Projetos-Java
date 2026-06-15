package SistemaDeVendas;

public class Venda extends Loja {
    private String produto;
    private double preco;

    // Métodos get e set para produto
    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }

    // Métodos get e set para preço
    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    // Método com estrutura condicional
    public void aplicarDesconto(double desconto) {
        if (desconto > 0 && desconto <= 50) {
            this.preco -= this.preco * (desconto / 100);
        } else {
            System.out.println("Desconto inválido.");
        }
    }
}
