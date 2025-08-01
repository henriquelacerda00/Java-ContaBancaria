package desafios;

import java.util.Scanner;

public class Areas {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int ladoQuadrado = 5;
        int raioCirculo = 3;
        System.out.println("Digite 1 para calcular a área de um quadro ou Digite 2 para calcular a área de um circulo");
        int numeroDigitado = leitura.nextInt();
        if (numeroDigitado == 1){
            System.out.println("Área do quadrado é igual a lado * lado :" + (ladoQuadrado * ladoQuadrado));
        } else if (numeroDigitado == 2) {
            System.out.println(String.format("Área do circulo é igual a Pi * raio ao quadrado : %.2f",Math.PI * Math.pow(raioCirculo,2)));

        }else {
            System.out.println("Opção não cadastrada.");
        }
    }
}
