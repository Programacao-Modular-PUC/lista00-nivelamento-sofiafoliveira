package atividade00.pm;

import java.util.Scanner;

/*
Questão 2

Faça um programa que leia 3 valores inteiros (x, y, z), guarde-os em um vetor e faça o seguinte:

- Calcule o maior dentre três números
- Calcule o menor dentre três números
- Diga se o número x está dentro do intervalo [y, z]
- Diga se o número x está fora do intervalo [y, z]
- Teste se x é divisível por y e por z
*/

public class Questao2 {

    public static void main(String[] args) {

        // Criando o Scanner para ler dados do teclado
        Scanner sc = new Scanner(System.in);

        // Criando um vetor para armazenar os 3 números
        int[] numeros = new int[3];

        // Leitura dos valores
        System.out.print("Digite o valor de x: ");
        numeros[0] = sc.nextInt();

        System.out.print("Digite o valor de y: ");
        numeros[1] = sc.nextInt();

        System.out.print("Digite o valor de z: ");
        numeros[2] = sc.nextInt();

        int x = numeros[0];
        int y = numeros[1];
        int z = numeros[2];

        // Encontrar o maior número
        int maior = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }

        System.out.println("Maior número: " + maior);

        // Encontrar o menor número
        int menor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("Menor número: " + menor);

        // Verificar se x está dentro do intervalo [y,z]
        if (x >= y && x <= z) {
            System.out.println("x está dentro do intervalo [" + y + ", " + z + "]");
        } else {
            System.out.println("x NÃO está dentro do intervalo [" + y + ", " + z + "]");
        }

        // Verificar se x está fora do intervalo
        if (x < y || x > z) {
            System.out.println("x está fora do intervalo [" + y + ", " + z + "]");
        }

        // Verificar divisibilidade
        if (x % y == 0 && x % z == 0) {
            System.out.println("x é divisível por y e por z");
        } else {
            System.out.println("x NÃO é divisível por y e por z");
        }

        sc.close();
    }
}