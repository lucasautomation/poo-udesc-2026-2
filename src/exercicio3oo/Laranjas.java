package exercicio3oo;

import java.util.Scanner;

public class Laranjas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de laranjas: ");
        float laranjas = scanner.nextInt();

        System.out.print("Digite o número de pessoas: ");
        float pessoas = scanner.nextInt();

        float porPessoa = laranjas / pessoas;

        System.out.println("Cada pessoa receberá " + porPessoa + " laranja(s).");

        scanner.close();
    }
}