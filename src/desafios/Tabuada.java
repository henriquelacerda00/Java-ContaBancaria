package desafios;

import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite Um número e será exibida a tabuada de 1 a 10");
        int numero = leitura.nextInt();


        for (int i = 0; i <= 10; i++) {
            if (numero<0){
                System.out.println("Apenas números positivos");
                return;
            }
            int multiplicacao = numero * i;
            System.out.printf("%d x %d = %d \n",numero,i,multiplicacao);
        }
    }
}
