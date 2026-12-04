package prova;

import java.util.Scanner;

public class Silo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a quantidade total de silos: ");
        int qtdeSilos = scanner.nextInt();

        if (qtdeSilos <= 0) {
            System.out.println("Erro: A quantidade de silos deve ser maior que zero. Encerrando o programa.");
            return;
        }
        double somaTemp = 0.0;
        int silosEmAlerta = 0;
        double maiorTemp = Double.NEGATIVE_INFINITY;

        for (int i = 1; i <= qtdeSilos; i++) {
            System.out.println("Digite a temperatura do silo " + i + " (°C): ");
            double tempAtual = scanner.nextDouble();

            somaTemp += tempAtual;
            if (tempAtual > 30.0) {silosEmAlerta++;}
            if (tempAtual > maiorTemp) {maiorTemp = tempAtual;}
        }
        double tempMedia = somaTemp / qtdeSilos;
        System.out.printf("Temperatura média dos silos: %.2f", tempMedia);
        System.out.println("Quantidade de silos em estado de alerta (> 30°C): " + silosEmAlerta);
        System.out.printf("Maior temperatura registrada: %.2f", maiorTemp);
    }
}
