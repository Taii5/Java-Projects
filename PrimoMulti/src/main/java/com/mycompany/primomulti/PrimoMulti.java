/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.primomulti;

import java.util.Scanner;

public class PrimoMulti {

    //Método da seleção (primo)//
    public static void primo (int num){
        
        if (num <=1){
            System.out.println("O número " + num + "não é primo." );
            return;
        }    
        
        int divisores = 0;
        for (int i=1; i<=num; i++){
            if (num % i == 0){
                divisores++;
            } 
        }
        
        if (divisores == 2){
            System.out.println("O número " + num + "é primo.");
        }else{
            System.out.println("O número" + num + " não é primo.");
        }
    }
    
    //Método seleção 2 (Múltiplo)//
    public static void multiplo (int num){
        if (num % 5 == 0){
            System.out.println("O número" + num + "È múltiplo de 5.");
        }else{
            System.out.println("O número" + num + "não é múltiplo de 5.");
        }
    }            
    
    //Método principal//
    public static void main (String[]args){
        Scanner leia = new Scanner(System.in);
        
        //Saída//
        System.out.println("Escolha uma opção:");
        System.out.println("1-Verificar se o número é primo.");
        System.out.println("2-Verificar se o número é múltiplo de 5.");
        
        //Escolha das duas opções//
        System.out.println("Escolha sua opção (1 ou 2):");
        int opcao = leia.nextInt();
        
        //Valor para ser verificado//
        System.out.println("Digite um valor de tipo inteiro.");
        int numero = leia.nextInt();
        
        //Estrutura de seleção//
        switch (opcao){
            case 1:
               primo(numero);
               
            case 2:
                multiplo(numero);
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }        
}
