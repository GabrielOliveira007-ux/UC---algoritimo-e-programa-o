import java.util.Scanner;

 class PesquisaPrefeitura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salario, somaSalarios = 0, maiorSalario = 0;
        int filhos, somaFilhos = 0, contador = 0, salarioAteMinimo = 0;
        final double SALARIO_MINIMO = 1.621; // valor atual do salário mínimo (exemplo)
        int opcao;

        do {
            System.out.print("Digite o salário: R$ ");
            salario = sc.nextDouble();

            System.out.print("Digite o número de filhos: ");
            filhos = sc.nextInt();

            somaSalarios += salario;
            somaFilhos += filhos;
            contador++;

            if (salario > maiorSalario) {
                maiorSalario = salario;
            }

            if (salario <= SALARIO_MINIMO) {
                salarioAteMinimo++;
            }

            System.out.print("Deseja continuar? (1 - Sim / 2 - Não): ");
            opcao = sc.nextInt();

        } while (opcao == 1);

        if (contador > 0) {
            double mediaSalarios = somaSalarios / contador;
            double mediaFilhos = (double) somaFilhos / contador;
            double percentualAteMinimo = (salarioAteMinimo * 100.0) / contador;

            System.out.println("\n--- RESULTADOS ---");
            System.out.printf("Média de salário da população: R$ %.2f%n", mediaSalarios);
            System.out.printf("Média de número de filhos: %.2f%n", mediaFilhos);
            System.out.printf("Maior salário: R$ %.2f%n", maiorSalario);
            System.out.printf("Percentual de pessoas com salário até 1 salário mínimo: %.2f%%%n", percentualAteMinimo);
        } else {
            System.out.println("Nenhum dado foi informado.");
        }

        sc.close();
    }
}
