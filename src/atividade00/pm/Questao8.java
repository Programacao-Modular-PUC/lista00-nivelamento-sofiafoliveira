package atividade00.pm;

import java.util.Scanner;

public class Questao8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 10;
        double[] precos = new double[n];
        int[] quantidades = new int[n];
        double salarioBase = 545.0;

        // Ler preços
        System.out.println("Digite o valor unitário de cada objeto:");
        for (int i = 0; i < n; i++) {
            System.out.print("Objeto " + (i+1) + ": ");
            precos[i] = sc.nextDouble();
        }

        // Ler quantidades vendidas
        System.out.println("\nDigite a quantidade vendida de cada objeto:");
        for (int i = 0; i < n; i++) {
            System.out.print("Objeto " + (i+1) + ": ");
            quantidades[i] = sc.nextInt();
        }

        double valorTotalVendas = 0;
        int posicaoMaisVendido = 0;

        System.out.println("\nRelatório de vendas:");
        System.out.println("Objeto | Quantidade | Valor Unitário | Valor Total");
        for (int i = 0; i < n; i++) {
            double total = precos[i] * quantidades[i];
            valorTotalVendas += total;
            if (quantidades[i] > quantidades[posicaoMaisVendido]) {
                posicaoMaisVendido = i;
            }
            System.out.printf("%6d | %10d | %13.2f | %11.2f\n", i+1, quantidades[i], precos[i], total);
        }

        double comissao = valorTotalVendas * 0.05;
        System.out.println("\nValor geral das vendas: R$ " + valorTotalVendas);
        System.out.println("Comissão do vendedor: R$ " + comissao);
        System.out.println("Valor do objeto mais vendido: R$ " + precos[posicaoMaisVendido] +
                           " na posição " + (posicaoMaisVendido+1));

        sc.close();
    }
}