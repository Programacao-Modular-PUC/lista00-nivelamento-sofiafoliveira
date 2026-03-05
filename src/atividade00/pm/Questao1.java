package atividade00.pm;

import java.util.Scanner;

public class Questao1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x;
        int fatorial = 1;

        System.out.print("Digite um número inteiro: ");
        x = sc.nextInt();

        for (int i = x; i > 0; i--) {
            fatorial = fatorial * i;
        }

        System.out.println("O fatorial de " + x + " é: " + fatorial);

        sc.close();
    }
}