import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double somaIdades = 0;
        int contPesadosBaixos = 0;
        int contAltos = 0;
        int contAltosJovens = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Pessoa " + i + ":");
            System.out.print("Idade: ");
            int idade = scan.nextInt();
            System.out.print("Peso: ");
            double peso = scan.nextDouble();
            System.out.print("Altura: ");
            double altura = scan.nextDouble();

            somaIdades += idade;
            if (peso > 90 && altura < 1.5) {
                contPesadosBaixos++;
            }
            if (altura > 1.9) {
                contAltos++;
                if (idade >= 10 && idade <= 30) {
                    contAltosJovens++;
                }
            }
        }

        double idadeMedia = somaIdades / 10;
        double porcentagem = (contAltos > 0) ? (contAltosJovens * 100.0 / contAltos) : 0;

        System.out.printf("A média das idades das 10 pessoas: %.2f%n", idadeMedia);
        System.out
                .println("Quantidade de pessoas com peso acima de 90kg e altura abaixo de 1,50m: " + contPesadosBaixos);
        System.out.printf("A porcentagem de pessoas entre 10 e 30 anos entre os que medem acima de 1,90m: %.1f%%%n",
                porcentagem);

        scan.close();
    }

}