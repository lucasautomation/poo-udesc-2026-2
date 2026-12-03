package exercicio3oo;

import java.util.Scanner;

public class Cigarro {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a quantos anos é fumante: ");
        float anos = scanner.nextFloat();

        System.out.println("Digite quantos cigarros fuma por dia: ");
        float cigarrosdia = scanner.nextFloat();

        System.out.println("Digite o preço da carteira de cigarro: ");
        float precocarteira = scanner.nextFloat();

        float carteira = cigarrosdia/20;
        float custo = carteira*precocarteira*365;
        float total = custo*anos;

        System.out.println("O Total gasto com cigarro no ano é: R$ " + total);
    }
}
