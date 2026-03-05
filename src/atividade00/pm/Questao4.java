package atividade00.pm;

import java.util.Scanner;

/*
Questão 4

Leia dois vetores de inteiros e calcule a união dos elementos
dos dois vetores (sem repetir valores).

O valor de n deve ser informado pelo usuário.
*/

public class Questao4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de n: ");
        int n = sc.nextInt();

        int[] vetor1 = new int[n];
        int[] vetor2 = new int[n];
        int[] uniao = new int[n * 2];

        int tamanho = 0;

        System.out.println("Digite os elementos do primeiro vetor:");

        for (int i = 0; i < n; i++) {
            vetor1[i] = sc.nextInt();
            uniao[tamanho] = vetor1[i];
            tamanho++;
        }

        System.out.println("Digite os elementos do segundo vetor:");

        for (int i = 0; i < n; i++) {

            vetor2[i] = sc.nextInt();

            boolean repetido = false;

            for (int j = 0; j < tamanho; j++) {

                if (vetor2[i] == uniao[j]) {
                    repetido = true;
                }

            }

            if (!repetido) {
                uniao[tamanho] = vetor2[i];
                tamanho++;
            }

        }

        System.out.println("União dos vetores:");

        for (int i = 0; i < tamanho; i++) {
            System.out.print(uniao[i] + " ");
        }

        sc.close();
    }
}