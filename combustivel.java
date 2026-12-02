import java.util.Scanner;

public class combustivel {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a Distância Pecorrida em KM ");

        double Km= sc.nextDouble();

        System.out.println("Digite  qtd de combustivel utilizada em Litros ");

        double L = sc.nextDouble();

        double Resultado= Km/L;

        if (Resultado < 8) {
            System.out.println("Baixo Rendimento  "  +Resultado);


        } else if (Resultado >=8 && Resultado <=12) {

            System.out.println("Rendimento Médio   " +Resultado);



        } else if (Resultado > 12) {

            System.out.println("Bom Redimento   "  + Resultado);


        }

    }
}