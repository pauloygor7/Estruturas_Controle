import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Double total = 0.0;
        Double vistaTotal = 0.0;
        Double prazoTotal = 0.0;

        for (int i = 1; i <= 15; i++) {
            System.out.println("A transação " + i + ", foi à vista (V) ou a prazo (P)?");
            char n = scan.next().toLowerCase().charAt(0);

            if (n == 'v') {
                System.out.println("O valor da compra à vista: R$ ");
                Double valor = scan.nextDouble();
                vistaTotal += valor;
                total += valor;
            } else if (n == 'p') {
                System.out.println("O valor da compra a prazo: R$ ");
                Double valor = scan.nextDouble();
                prazoTotal += valor;
                total += valor;
            } else {
                System.out.println("Opção de pagamento inválida! Tente novamente.");
                i--;
            }
        }

        Double primeiraParcelaPrazo = prazoTotal / 3;

        System.out.println("----- Resumo das Transações -----");
        System.out.printf("Total das compras à vista: R$ %.2f%n", vistaTotal);
        System.out.printf("Total das compras a prazo: R$ %.2f%n", prazoTotal);
        System.out.printf("Valor total das compras: R$ %.2f%n", total);
        System.out.printf("Valor da primeira prestação (1/3 das compras a prazo): R$ %.2f%n", primeiraParcelaPrazo);

        scan.close();
    }
}
