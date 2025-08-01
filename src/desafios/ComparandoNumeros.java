package desafios;

import java.util.Scanner;

public class ComparandoNumeros {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite 2 números inteiros.");
        int num1 = leitura.nextInt();
        int num2 = leitura.nextInt();

        if (num1 == num2){
            System.out.println("Numeros são iguais");
        }

        if (num1 != num2){
            System.out.println("Numeros são diferentes");
            if (num1 > num2){
                System.out.printf("Primeiro numero : %d é maior que o segundo: %d",num1,num2);
            } else {
                System.out.printf("Primeiro numero : %d é menor que o segundo: %d", num1, num2);
            }
        }
    }
}
