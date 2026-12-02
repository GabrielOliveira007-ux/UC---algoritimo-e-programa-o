import java.util.Scanner;

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int numeroSecreto = 42;
    int[] palpites = new int[100];

    int tentativa = 0;
    int palpite;

    do {
        System.out.print("Digite seu palpite: ");
        palpite = sc.nextInt();

        tentativa++;

        if (palpite != numeroSecreto) {
            palpites[tentativa - 1] = palpite;

            if (palpite < numeroSecreto) {
                System.out.println("O numero secreto e MAIOR!");
            } else {
                System.out.println("O numero secreto e MENOR!");
            }
        }

    } while (palpite != numeroSecreto);

    System.out.println("\nParabens, voce adivinhou!");
    System.out.println("O numero secreto e " + numeroSecreto + "!");

    System.out.println("\nTentativas: " + tentativa);

    System.out.println("\nPalpites errados:");

    for (int i = 0; i < tentativa - 1; i++) {
        System.out.println((i + 1) + ") " + palpites[i]);
    }

    System.out.println((tentativa) + ") " + numeroSecreto + " (acertou!)");

    sc.close();
}