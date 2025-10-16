import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int cont = 0;
        double somaAlturas = 0;

        System.out.print("Digite a idade (0 ou menor para encerrar): ");
        int idade = scan.nextInt();

        while (idade > 0) {
            System.out.print("Digite a altura em metros: ");
            double altura = scan.nextDouble();

            if (idade > 50) {
                somaAlturas += altura;
                cont++;
            }

            System.out.print("Digite a idade (0 ou menor para encerrar): ");
            idade = scan.nextInt();
        }

        if (cont > 0)
            System.out.println("Média das alturas de pessoas com mais de 50 anos: " + (somaAlturas / cont));
        else
            System.out.println("Nenhuma pessoa com mais de 50 anos.");

        scan.close();
    }
}
