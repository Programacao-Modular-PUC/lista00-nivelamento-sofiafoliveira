package atividade00.pm;

import java.util.Scanner;

public class Questao6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numAlunos = 10;
        int numQuestoes = 8;
        char[] gabarito = new char[numQuestoes];

        // Ler gabarito
        System.out.println("Digite o gabarito da prova (8 questões, letras maiúsculas A-D):");
        for (int i = 0; i < numQuestoes; i++) {
            gabarito[i] = sc.next().toUpperCase().charAt(0);
        }

        int[] notas = new int[numAlunos];
        int aprovados = 0;

        // Ler respostas dos alunos
        for (int a = 0; a < numAlunos; a++) {
            System.out.println("\nDigite o número do aluno " + (a + 1) + ":");
            int numeroAluno = sc.nextInt();
            char[] respostas = new char[numQuestoes];
            System.out.println("Digite as respostas do aluno " + numeroAluno + " (8 letras A-D):");
            for (int q = 0; q < numQuestoes; q++) {
                respostas[q] = sc.next().toUpperCase().charAt(0);
                if (respostas[q] == gabarito[q]) {
                    notas[a]++;
                }
            }
            System.out.println("Aluno " + numeroAluno + " - Nota: " + notas[a]);
            if (notas[a] >= 6) aprovados++;
        }

        double percentualAprovacao = ((double) aprovados / numAlunos) * 100;
        System.out.println("\nPercentual de aprovação: " + percentualAprovacao + "%");

        sc.close();
    }
}