import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int contIdade = 0;
        int contPeso = 0;
        int contAltura = 0;
        double somaAltura = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.println("Pessoa " + i + ": ");
            System.out.println("Idade: ");
            int idade = scan.nextInt();
            System.out.println("Altura em metros : ");
            double altura = scan.nextDouble();
            System.out.println("Peso em kg: ");
            double peso = scan.nextDouble();

            if (idade > 50) {
                contIdade++;
            }
            if (idade >= 10 && idade <= 20) {
                somaAltura += altura;
                contAltura++;
            }
            if (peso < 40) {
                contPeso++;
            }

        }

        double alturaMedia = somaAltura / contAltura;
        double porcentagemPeso = (contPeso > 0) ? (contPeso / 5) * 100 : 0;

        System.out.println("A quantidade de pessoas com idade superior a 50 anos é: " + contIdade + " pessoa(s).");
        System.out.printf("A média das alturas das pessoas com idade entre 10 e 20 anos é: %.2f metros.%n",
                alturaMedia);
        System.out.println("A porcentagem de pessoas com peso inferior a 40 kg entre todas as pessoas analisadas é: "
                + porcentagemPeso + "%");

        scan.close();
    }
}
