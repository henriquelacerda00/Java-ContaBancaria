package desafios;

import java.util.Scanner;

public class ParOuImpar {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite um numero inteiro maior que 0");
        int numeroDigitado = leitura.nextInt();
        if (numeroDigitado<0){
            System.out.println("Apenas números positivos");
            return;
        }

        if (numeroDigitado % 2 == 0){
            System.out.println("Numero par");
        }else {
            System.out.println("Numero Impar");
        }
    }
}
