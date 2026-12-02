import java.util.Scanner;

public class EmPrestimo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu salário ");

        double salario= sc.nextDouble();

        System.out.println("Digite sua idade ");

        int idade= sc.nextInt();

        System.out.println("Digite o valor da parcela ");

        double Parcela = sc.nextDouble();

        double desconto = salario * 0.25;

        double valor_final= salario - desconto;


        if (salario >= 2.500 && idade >=21 && valor_final < salario) {
            System.out.println("Emprestimo autorizado ");

        }else {
            System.out.println("Emprestimo não autorizado ");
        }




    }
}