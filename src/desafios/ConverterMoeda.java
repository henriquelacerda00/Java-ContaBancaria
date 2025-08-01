package desafios;

public class ConverterMoeda {
    public static void main(String[] args) {
        double valorDolar = 50;
        double valorEmReal = valorDolar * 4.94;
        System.out.println(String.format("R$ %.2f",valorEmReal));
    }
}
