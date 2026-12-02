import java.util.Scanner;

public class Senha {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int Senha_concedido= 88451014;


        System.out.println("Digite sua Senha ");

        int senha = sc.nextInt();



        if (senha == Senha_concedido) {
            System.out.println("Senha correta ");


        }else {
            System.out.println("Senha Incorreta ");
        }




    }
}