package br.faseh.edaa.arvore;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArvoreBinaria arvore = new ArvoreBinaria();

        System.out.println("Quantos números deseja inserir?");
        int quantidade = scanner.nextInt();

        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite um número: ");
            int numero = scanner.nextInt();

            arvore.inserir(new NoBinario(numero));
        }

        System.out.print("Em ordem: ");
        arvore.emOrdem();

        scanner.close();
    }
}