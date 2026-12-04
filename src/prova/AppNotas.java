package prova;

import java.util.Scanner;

public class AppNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aluno[] alunos = new Aluno[3];
        for (int i = 0; i < alunos.length; i++) {
            System.out.println("--- Cadastro do " + (i + 1) + "º Aluno ---");
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Nota 1: ");
            double nota1 = sc.nextDouble();
            System.out.print("Nota 2: ");
            double nota2 = sc.nextDouble();
            System.out.print("Nota 3: ");
            double nota3 = sc.nextDouble();

            sc.nextLine();

            alunos[i] = new Aluno(nome, nota1, nota2, nota3);
            System.out.println();
        }
        for (int i = 0; i < alunos.length; i++) {
            System.out.println(alunos[i].toString());
        }
        int aprovados = 0;
        int recuperacao = 0;
        int reprovados = 0;

        for (int i = 0; i < alunos.length; i++) {
            String situacao = alunos[i].obterSituacao();

            if (situacao.equals("aprovado")) {aprovados++;}
            else if (situacao.equals("em recuperação")) {recuperacao++;}
            else {reprovados++;}
        }
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Em recuperação: " + recuperacao);
        System.out.println("Reprovados: " + reprovados);
    }
}
