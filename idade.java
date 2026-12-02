import java.util.Scanner;

public class idade {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu ano de Nascimento");

        int Ano_nas= sc.nextInt();

        System.out.println("Digite o ano Atual ");

        int Ano_atual= sc.nextInt();


        int Resultado_idade= Ano_atual - Ano_nas;

        if (Resultado_idade <= 11) {
            System.out.println("Criança !!"+Resultado_idade);

        } else if (Resultado_idade >11 && Resultado_idade <=17) {

            System.out.println("Adolescente!!"+Resultado_idade);


        } else if (Resultado_idade >17 && Resultado_idade <=59) {

            System.out.println("Adulto!!" + Resultado_idade);


        } else if (Resultado_idade > 59) {

            System.out.println("Idoso!!"+ Resultado_idade);

        }


    }
}