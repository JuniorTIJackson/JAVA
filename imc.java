import java.util.Scanner;

public class imc {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("Digite seu Peso ");

        double Peso= sc.nextDouble();

        System.out.println("Digite sua Altura ");

        double Altura = sc.nextDouble();

        double imc= Peso / (Altura * Altura);


        if (imc <= 18.5) {
            System.out.println(imc + "Abaixo do Peso ");


        }else if (imc >18.5 && imc <=24.9) {

            System.out.println(imc+ " Peso Normal ");


        } else if (imc >24.9 && imc <=29.9) {

            System.out.println(imc+ "Sobrepeso");


        } else if (imc >=30) {

            System.out.println(imc +"Obesidade ");


        }


    }
}