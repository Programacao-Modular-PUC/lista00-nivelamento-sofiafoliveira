package atividade00.pm;

import java.util.Scanner;

public class Questao5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;
        int maiorIdade = Integer.MIN_VALUE;
        int menorIdade = Integer.MAX_VALUE;
        int mulheres18a35OlhosVerdesCabelosLouros = 0;

        while (true) {
            System.out.print("Digite a idade (-1 para sair): ");
            idade = sc.nextInt();
            if (idade == -1) break; // final da entrada

            // atualizar maior e menor idade
            if (idade > maiorIdade) maiorIdade = idade;
            if (idade < menorIdade) menorIdade = idade;

            sc.nextLine(); // consumir o enter
            System.out.print("Digite o sexo (M/F): ");
            String sexo = sc.nextLine().toUpperCase();

            System.out.print("Digite a cor dos olhos (azuis/verdes/castanhos): ");
            String olhos = sc.nextLine().toLowerCase();

            System.out.print("Digite a cor dos cabelos (louros/castanhos/pretos): ");
            String cabelos = sc.nextLine().toLowerCase();

            // verificar condição da mulher específica
            if (sexo.equals("F") && idade >= 18 && idade <= 35 &&
                olhos.equals("verdes") && cabelos.equals("louros")) {
                mulheres18a35OlhosVerdesCabelosLouros++;
            }
        }

        System.out.println("\nMaior idade: " + maiorIdade);
        System.out.println("Menor idade: " + menorIdade);
        System.out.println("Quantidade de mulheres 18-35 com olhos verdes e cabelos louros: " + mulheres18a35OlhosVerdesCabelosLouros);

        sc.close();
    }
}