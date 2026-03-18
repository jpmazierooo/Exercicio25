/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.exercicio25;

import javax.swing.JOptionPane;

/**
 *
 * @author João Pedro Maziero
 */
public class Exercicio25 {

    public static void main(String[] args) {
        int qtde = 20;
        int numero[] = new int[qtde];
        double soma, media;
        soma = 0;
        for (int i = 0; i < qtde; i++) {
            numero[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero:"));

        }
        for (int i = 0; i < qtde; i++) {
            soma = soma + numero[i];
            }
            media = soma / qtde;
            JOptionPane.showMessageDialog(null, "A soma é: " + soma + "\nA média é: " + media);

        }
    }
