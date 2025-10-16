import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int faixa1 = 0;
        int faixa5 = 0;

        double porcentagemFaixa1;
        double porcentagemFaixa5;

        for (int i = 1; i <= 8; i++) {
            System.out.println("Qual a idade da pessoa " + i + ": ");
            int idade = scan.nextInt();

            if (idade <= 15) {
                faixa1++;
            } else if (idade > 60) {
                faixa5++;
            }
        }

        porcentagemFaixa1 = ((faixa1 / 8.0) * 100);
        porcentagemFaixa5 = ((faixa5 / 8.0) * 100);

        System.out.println(
                "A porcentagem de pessoas na primeira faixa etária (até 15 anos) é: " + porcentagemFaixa1 + "%");
        System.out.println(
                "A porcentagem de pessoas na última faixa etária (acima de 60 anos) é: " + porcentagemFaixa5 + "%");

        scan.close();
    }
}
