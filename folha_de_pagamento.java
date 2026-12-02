import java.util.Scanner;

public class folha_de_pagamento {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("Digite seu salário");

        double salario = sc.nextDouble();

        System.out.println("Digite os anos da empresa ");

        int anos = sc.nextInt();

        if (salario <=2000 && anos < 5 ) {

            System.out.println("Sem Descontos ");

        } else if (salario <=2000 && anos >=5) {

            System.out.println("Calculando");

            double Bonus = salario + 300;
            System.out.println("Valor final é de: " + Bonus);


        }
        


    }
}