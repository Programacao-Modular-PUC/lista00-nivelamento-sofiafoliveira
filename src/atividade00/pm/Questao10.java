package atividade00.pm;

import java.util.Scanner;

public class Questao10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] vendas = new double[12][4];
        String[] meses = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
                          "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

        // Ler vendas mês x semana
        for (int i = 0; i < 12; i++) {
            System.out.println("\nDigite as vendas do mês " + meses[i] + ":");
            for (int j = 0; j < 4; j++) {
                System.out.print("Semana " + (j+1) + ": ");
                vendas[i][j] = sc.nextDouble();
            }
        }

        // Total vendido em cada mês
        System.out.println("\nTotal vendido por mês:");
        double totalAno = 0;
        for (int i = 0; i < 12; i++) {
            double totalMes = 0;
            for (int j = 0; j < 4; j++) {
                totalMes += vendas[i][j];
            }
            totalAno += totalMes;
            System.out.println(meses[i] + ": R$ " + totalMes);
        }

        // Total vendido por semana
        System.out.println("\nTotal vendido por semana durante o ano:");
        for (int j = 0; j < 4; j++) {
            double totalSemana = 0;
            for (int i = 0; i < 12; i++) {
                totalSemana += vendas[i][j];
            }
            System.out.println("Semana " + (j+1) + ": R$ " + totalSemana);
        }

        // Total vendido no ano
        System.out.println("\nTotal vendido no ano: R$ " + totalAno);

        sc.close();
    }
}