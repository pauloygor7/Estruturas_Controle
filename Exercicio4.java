import java.util.Scanner;

public class Exercicio4 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int n = scan.nextInt();

        for (int i = 1; i <= 10; i++) {

            int multiplicacao = i * n;
            System.out.println(n + " x " + i + " = " + multiplicacao);
        }

        scan.close();
    }
}
