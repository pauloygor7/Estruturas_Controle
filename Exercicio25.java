import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double valor;
        double totalInvestido = 0;
        double totalJuros = 0;

        System.out.print("Código do cliente (0 ou menor para encerrar): ");
        int codigo = scan.nextInt();

        while (codigo > 0) {
            System.out.print("Tipo de investimento (1-Poupança, 2-Plus, 3-Renda Fixa): ");
            int tipo = scan.nextInt();
            System.out.print("Valor aplicado: R$");
            valor = scan.nextDouble();

            double juros = switch (tipo) {
                case 1 -> valor * 0.015;
                case 2 -> valor * 0.02;
                case 3 -> valor * 0.04;
                default -> 0;
            };

            double rendimento = valor + juros;
            System.out.println("Rendimento mensal: R$" + rendimento);

            totalInvestido += valor;
            totalJuros += juros;

            System.out.print("Código do próximo cliente (0 ou menor para encerrar): ");
            codigo = scan.nextInt();
        }

        System.out.println("Total investido: R$" + totalInvestido);
        System.out.println("Total de juros pagos: R$" + totalJuros);

        scan.close();
    }
}
