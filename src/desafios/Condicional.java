package desafios;

public class Condicional {
    public static void main(String[] args) {
        int anoDeLancamento = 2022;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;
        String tipoPlano = "plus";

        if (anoDeLancamento >= 2022){
            System.out.println("Lançamentos recentes");
        }else{
            System.out.println("Filme retrô que vale a pena assistir");
        }

        if(incluidoNoPlano && tipoPlano.equals("plus")){
            System.out.println("Filme liberado");
        }else{
            System.out.println("Faça o upgrade do plano");
        }
    }
}
