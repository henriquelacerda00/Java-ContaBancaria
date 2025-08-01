package desafios;

import java.util.Random;
import java.util.Scanner;

public class NumeroAleatorio {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int tentativas = 0;
        int numeroAleatorio = new Random().nextInt(100);
        System.out.println("Digite seu nome:");
        String nome = leitura.nextLine();
        int numero = 0;

        while(tentativas < 5){
            System.out.println("Digite um numero de 0 a 100");
            numero = leitura.nextInt();
            tentativas++;
            if (numero<0 || numero > 100){
                System.out.println("O numero precisa ser entre 0 e 100");
                return;
            }

            if (numero < numeroAleatorio){
                System.out.println("Número secreto é maior.");

            } else if (numero > numeroAleatorio) {
                System.out.println("Numero secreto é menor.");
            }else {
                System.out.printf("Parabens %s você acertou o número secreto em %d tentativas",nome,tentativas);
                break;
            }
        }

        if(tentativas == 5 && numero != numeroAleatorio){
            System.out.printf("Infelizmente %s você não acertou o numero secreto: %d. As 5 tentativas acabaram :(",nome,numeroAleatorio);
        }
    }
}
