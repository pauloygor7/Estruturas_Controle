import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int somaPrimos = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o número " + i + ": ");
            int n = scan.nextInt();

            if (numeroPrimo(n)) {
                somaPrimos += n;
            }
        }

        System.out.println("Soma dos primos: " + somaPrimos);

        scan.close();
    }

    public static boolean numeroPrimo(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
