import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int idade;
        int soma = 0;
        int cont = 0;

        System.out.print("Digite uma idade (0 para encerrar): ");
        idade = scan.nextInt();

        while (idade != 0) {
            soma += idade;
            cont++;
            System.out.print("Digite outra idade (0 para encerrar): ");
            idade = scan.nextInt();
        }

        if (cont > 0)
            System.out.println("Média das idades: " + ((double) soma / cont) + " anos");
        else
            System.out.println("Nenhuma idade foi informada!");

        scan.close();
    }
}
