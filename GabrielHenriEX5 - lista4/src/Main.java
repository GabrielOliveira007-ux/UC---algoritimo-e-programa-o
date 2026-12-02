import java.util.Scanner;

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    double[] pesos = new double[6];

    for (int i = 0; i < 6; i++) {
        System.out.print("Digite o peso da caixa " + (i + 1) + ": ");
        pesos[i] = sc.nextDouble();
    }

    System.out.print("\nDigite o peso que deseja pesquisar: ");
    double referencia = sc.nextDouble();

    int quantidade = 0;

    for (int i = 0; i < 6; i++) {
        if (pesos[i] == referencia) {
            quantidade++;
        }
    }

    if (quantidade > 0) {
        System.out.println("O peso foi encontrado " + quantidade + " vez(es).");
    } else {
        System.out.println("Valor nao localizado na amostragem.");
    }

    sc.close();
}