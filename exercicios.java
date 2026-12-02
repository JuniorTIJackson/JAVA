import java.util.Scanner;

public class exercicios {

    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor em reais ");

        double Reais = sc.nextDouble();

        double dolar=5.58;

        double Resultado = Reais / dolar;

        System.out.println("O valor em dolar é de : "+Resultado);






    }
}