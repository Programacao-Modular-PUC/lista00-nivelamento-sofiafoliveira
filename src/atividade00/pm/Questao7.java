package atividade00.pm;

import java.util.Scanner;

public class Questao7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] temperaturas = new double[12];
        String[] meses = {"janeiro", "fevereiro", "março", "abril", "maio", "junho",
                          "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"};

        // Ler temperatura de cada mês
        for (int i = 0; i < 12; i++) {
            System.out.print("Digite a temperatura média de " + meses[i] + ": ");
            temperaturas[i] = sc.nextDouble();
        }

        double maiorTemp = temperaturas[0];
        double menorTemp = temperaturas[0];
        int mesMaior = 0;
        int mesMenor = 0;

        // Encontrar maior e menor temperatura
        for (int i = 1; i < 12; i++) {
            if (temperaturas[i] > maiorTemp) {
                maiorTemp = temperaturas[i];
                mesMaior = i;
            }
            if (temperaturas[i] < menorTemp) {
                menorTemp = temperaturas[i];
                mesMenor = i;
            }
        }

        System.out.println("\nMaior temperatura do ano: " + maiorTemp + "°C em " + meses[mesMaior]);
        System.out.println("Menor temperatura do ano: " + menorTemp + "°C em " + meses[mesMenor]);

        sc.close();
    }
}