import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int contIdade = 0;
        int contAltura = 0;
        int contOlhosA = 0;
        int contRuivoNaoA = 0;
        double somaIdadeA = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.println("Pessoa " + i + ":");
            System.out.print("Idade: ");
            int idade = scan.nextInt();
            System.out.print("Peso: ");
            double peso = scan.nextDouble();
            System.out.print("Altura: ");
            double altura = scan.nextDouble();
            System.out.print("Cor dos olhos (A, P, V, C): ");
            String olhos = scan.next().toLowerCase();
            System.out.print("Cor do cabelo (P, C, L, R): ");
            String cabelo = scan.next().toLowerCase();

            if (idade > 50 && peso < 60) {
                contIdade++;
            }
            if (altura < 1.5) {
                somaIdadeA += idade;
                contAltura++;
            }
            if (olhos.equals("a")) {
                contOlhosA++;
            }
            if (cabelo.equals("r") && !olhos.equals("a")) {
                contRuivoNaoA++;
            }
        }

        double mediaIdade = (contAltura > 0) ? somaIdadeA / contAltura : 0;
        double porcentagemA = (contOlhosA * 100.0) / 6;

        System.out.println("Pessoa(s) com idade acima de 50 e peso abaixo de 60: " + contIdade);
        System.out.printf("A média das idades das pessoas com altura abaixo de 1,50m: %.2f%n", mediaIdade);
        System.out.printf("A porcentagem de pessoas com olhos azuis: %.1f%%%n", porcentagemA);
        System.out.println("A quantidade de pessoas Ruivos sem olhos azuis: " + contRuivoNaoA);

        scan.close();
    }
}
