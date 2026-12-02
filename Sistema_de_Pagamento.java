import java.util.Scanner;

public class Sistema_de_Pagamento {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor da compra ");

        double valor_da_compra= sc.nextDouble();

        sc.nextLine();

        System.out.println("Digite a forma de pagamento= (Dinheiro 10%), (pix 8%), (cartão sem desconto) ");

        String Escolha= sc.nextLine();




        if (Escolha.equalsIgnoreCase("Dinheiro")) {
            double desconto= valor_da_compra * 0.1;

            double valor_final= valor_da_compra - desconto;

            System.out.println(" Valor final da compra é de:  "+valor_final);



        }else if (Escolha.equalsIgnoreCase("Pix")) {

            double desconto=valor_da_compra * 0.08;

            double valor_final = valor_da_compra - desconto;

            System.out.println("O valor final é de:  "+valor_final);



        } else if (Escolha.equalsIgnoreCase("Cartão")) {

            System.out.println("valor final é de: "+valor_da_compra);


        }


    }
}