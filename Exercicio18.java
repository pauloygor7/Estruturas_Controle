import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int cont = 0;
        int mulheres200 = 0;
        double somaSalario = 0;
        double menorSalario = Double.MAX_VALUE;
        int maiorIdade = Integer.MIN_VALUE;
        int menorIdade = Integer.MAX_VALUE;
        char sexoMenorSalario = ' ';
        int idadeMenorSalario = 0;

        System.out.print("Idade (negativa para encerrar): ");
        int idade = scan.nextInt();

        while (idade >= 0) {
            System.out.print("Sexo (M/F): ");
            char sexo = scan.next().toLowerCase().charAt(0);
            System.out.print("Salário: R$");
            double salario = scan.nextDouble();

            somaSalario += salario;
            cont++;

            if (idade > maiorIdade) {
                maiorIdade = idade;
            }
            if (idade < menorIdade) {
                menorIdade = idade;
            }

            if (sexo == 'f' && salario <= 200) {
                mulheres200++;
            }

            if (salario < menorSalario) {
                menorSalario = salario;
                sexoMenorSalario = sexo;
                idadeMenorSalario = idade;
            }

            System.out.print("Idade (negativa para encerrar): ");
            idade = scan.nextInt();
        }

        if (cont > 0) {
            System.out.println("Média salarial: R$" + (somaSalario / cont));
            System.out.println("Maior idade: " + maiorIdade);
            System.out.println("Menor idade: " + menorIdade);
            System.out.println("Mulheres com salário abaixo ou igual a R$200: " + mulheres200);
            System.out
                    .println("Pessoa com menor salário: idade " + idadeMenorSalario + " anos, sexo " + sexoMenorSalario
                            + ", salário R$" + menorSalario);
        } else {
            System.out.println("Nenhum dado foi informado!");
        }

        scan.close();
    }
}
