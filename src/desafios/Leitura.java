package desafios;

import java.util.Scanner;

public class Leitura {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("digite seu filme favorito");
        String filme = leitura.nextLine();
        System.out.println("qual o ano de lançamento?");
        int anoLancamento = leitura.nextInt();
        System.out.println("diga sua avaliação");
        double avaliacao = leitura.nextDouble();
        System.out.printf("""
                filme favorito : %s
                ano de lancamento: %d
                avaliacao : %.2f
                """,filme , anoLancamento,avaliacao);
    }
}
