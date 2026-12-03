package exercicio3oo;

import java.util.Scanner;

public class Pao {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Programa para calcular o gasto com pão francês por ano!");
        System.out.println("-----------------------------------------------------------");

        System.out.println("Digite a quantidade pão consumido por dia:");
        float paoDia = scanner.nextFloat();

        System.out.println("Digite o preço da cada pãozinho");
        float precopao = scanner.nextFloat();
        float ano = 365;

        float total = paoDia*precopao*ano;
        System.out.println("O gasto total por ano é: R$ " + total);


    }
}
