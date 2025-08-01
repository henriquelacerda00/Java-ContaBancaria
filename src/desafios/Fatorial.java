package desafios;

import java.util.Scanner;

public class Fatorial {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite um número e descubra o fatorial");
        int numeroDigitado = leitura.nextInt();
        int contador = numeroDigitado;
        if (numeroDigitado<0){
            System.out.println("Apenas numeros positivos");
        }
        int fatorial =1;

        for (int i = 1; i <= numeroDigitado; i++) {
            fatorial *=i;

        }
        System.out.printf("O fatorial de %d é %d\n", numeroDigitado, fatorial);
    }
}
