import java.util.Scanner;

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    double[] temperaturas = new double[5];
    String[] dias = {
            "Segunda-feira",
            "Terça-feira",
            "Quarta-feira",
            "Quinta-feira",
            "Sexta-feira"
    };

    double soma = 0;

    for (int i = 0; i < 5; i++) {
        System.out.print("Digite a temperatura de " + dias[i] + ": ");
        temperaturas[i] = scanner.nextDouble();
        soma += temperaturas[i];
    }

    double media = soma / 5;

    System.out.println("\nTemperatura média da semana: " + media + "°C");

    System.out.println("Dias com temperatura acima da média:");

    for (int i = 0; i < 5; i++) {
        if (temperaturas[i] > media) {
            System.out.println(dias[i] + ": " + temperaturas[i] + "°C");
        }
    }

    scanner.close();
}