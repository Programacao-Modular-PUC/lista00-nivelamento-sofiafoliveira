package atividade00.pm;

import java.util.Scanner;

/*
Questão 3

Leia dois vetores de inteiros representando o número de matrícula de n alunos
matriculados respectivamente nas disciplinas de Programação e Modelagem.

Imprima o número de matrícula dos alunos que estão matriculados simultaneamente
nas duas disciplinas (interseção dos vetores).

O valor de n é lido pelo teclado.
*/

public class Questao3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de n: ");
        int n = sc.nextInt();

        int[] programacao = new int[n];
        int[] modelagem = new int[n];

        System.out.println("Digite as matrículas da disciplina Programação:");

        for (int i = 0; i < n; i++) {
            programacao[i] = sc.nextInt();
        }

        System.out.println("Digite as matrículas da disciplina Modelagem:");

        for (int i = 0; i < n; i++) {
            modelagem[i] = sc.nextInt();
        }

        System.out.println("Matrículas presentes nas duas disciplinas:");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (programacao[i] == modelagem[j]) {
                    System.out.println(programacao[i]);
                }

            }

        }

        sc.close();
    }
}