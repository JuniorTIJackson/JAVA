import java.util.Scanner;

public class Velocidade {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sua Velocidade ");

        int velocidade= sc.nextInt();

        if (velocidade <= 60 ) {
            System.out.println("Velocidade Permitida");

        } else if (velocidade > 60 && velocidade <=80) {

            System.out.println("Atenção");

        } else if (velocidade > 80  ) {
            System.out.println("Velocidade acima da Média ");

        }


    }
}