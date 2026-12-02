import java.util.Scanner;

public class Sistema_De_classificação_de_Produto {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor do Produto ");

        double valor_Produto= sc.nextDouble();

        System.out.println("Digite a quantidade no estoque ");

        double qtd_estoque= sc.nextDouble();


        if (valor_Produto > 1000 && qtd_estoque < 5 ) {

            System.out.println("Produto caro e com Estoque baixo");


        } else if (valor_Produto > 1000 && qtd_estoque >= 5 ) {

            System.out.println("Produto caro ");

        } else if (valor_Produto <=1000 && qtd_estoque < 5){

            System.out.println(" Produto barato e com estoque baixo ");


        } else if (valor_Produto <=1000 && qtd_estoque >= 5 ) {

            System.out.println("Produto barato");


        }


    }
}