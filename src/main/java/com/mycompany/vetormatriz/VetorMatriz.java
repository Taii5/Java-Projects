/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vetormatriz;

import java.util.Scanner;

public class VetorMatriz {
    
    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        int[] vetor = new int[10];
        System.out.println("Digite 10 números inteiros para o vetor:");

        for (int i = 0; i < vetor.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            vetor[i] = leia.nextInt();
        }

        int maior = vetor[0];
        for (int i = 1; i < vetor.length; i++) {
            if (vetor[i] > maior) {
                maior = vetor[i];
            }
        }

        System.out.println("\n O maior número digitado no vetor foi: " + maior);

        int[][] matriz = new int[6][2];
        System.out.println("\nDigite os valores da matriz 6x2:");

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = leia.nextInt();
            }
        }

        System.out.println("\n Média de cada linha da matriz:");
        for (int i = 0; i < 6; i++) {
            double media = (matriz[i][0] + matriz[i][1]) / 2.0;
            System.out.println("Linha " + (i + 1) + ": " + media);
        }
    }
}
