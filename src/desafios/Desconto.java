package desafios;

public class Desconto {
    public static void main(String[] args) {
        double precoOriginal = 88.99;
        double percentualDesconto = 10.0;
        double valorDesconto = (percentualDesconto/100.0) * precoOriginal;
        double novoPreco = precoOriginal - valorDesconto;

        System.out.printf("""
                preço original : %.2f
                Desconto: R$ %.2f
                Novo preco com desconto: R$ %.2f
                """,precoOriginal,valorDesconto,novoPreco);
    }
}
