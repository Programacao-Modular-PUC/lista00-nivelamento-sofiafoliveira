package atividade00.pm;

import java.util.Scanner;

public class Questao9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[6];

        // Ler 6 números
        for (int i = 0; i < 6; i++) {
            System.out.print("Digite o número " + (i+1) + ": ");
            numeros[i] = sc.nextInt();
        }

        int somaPares = 0;
        int qtdImpares = 0;

        System.out.println("\nNúmeros pares digitados:");
        for (int i = 0; i < 6; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println("numero " + numeros[i] + " na posição " + (i+1));
                somaPares += numeros[i];
            }
        }
        System.out.println("Soma dos pares = " + somaPares);

        System.out.println("\nNúmeros ímpares digitados:");
        for (int i = 0; i < 6; i++) {
            if (numeros[i] % 2 != 0) {
                System.out.println("numero " + numeros[i] + " na posição " + (i+1));
                qtdImpares++;
            }
        }
        System.out.println("Quantidade de ímpares = " + qtdImpares);

        sc.close();
    }
}