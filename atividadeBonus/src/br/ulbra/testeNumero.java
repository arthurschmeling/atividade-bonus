
package br.ulbra;

import java.util.ArrayList;
import java.util.Scanner;


public class testeNumero {
    public static void main(String[] args) {
       numero lista = new numero();
        Scanner ler = new Scanner(System.in);

        ArrayList<Integer> copia = new ArrayList<>();

        int op = 1;

        while (op != 0) {

            System.out.println("\n===== MENU =====");
            System.out.println("1-Adicionar Número");
            System.out.println("2-Listar Números");
            System.out.println("3-Listar Pares");
            System.out.println("4-Listar Ímpares");
            System.out.println("5-Atualizar Número");
            System.out.println("6-Deletar Número");
            System.out.println("7-Buscar Número");
            System.out.println("8-Média");
            System.out.println("9-Maior e Menor");
            System.out.println("10-Ordenar Lista");
            System.out.println("11-Ver lista original");
            System.out.println("0-Sair");

            op = ler.nextInt();

            if (op == 1) {
                System.out.println("Digite um número:");
                lista.adicionar(ler.nextInt());

            } else if (op == 2) {
                lista.listar();

            } else if (op == 3) {
                lista.listarPares();

            } else if (op == 4) {
                lista.listarImpares();

            } else if (op == 5) {
                System.out.println("Digite o índice:");
                int i = ler.nextInt();
                System.out.println("Novo valor:");
                int v = ler.nextInt();
                lista.atualizar(i, v);

            } else if (op == 6) {
                System.out.println("Digite o índice:");
                lista.remover(ler.nextInt());

            } else if (op == 7) {
                System.out.println("Digite o número:");
                lista.buscar(ler.nextInt());

            } else if (op == 8) {
                lista.media();

            } else if (op == 9) {
                lista.maxMin();

            } else if (op == 10) {

                if (lista.getLista().isEmpty()) {
                    System.out.println("Lista vazia");
                } else {

                    copia = new ArrayList<>(lista.getLista());

                    System.out.println("1-Crescente 2-Decrescente");
                    int tipo = ler.nextInt();

                    if (tipo == 1) {
                        lista.ordenarCrescente();
                    } else {
                        lista.ordenarDecrescente();
                    }

                    lista.listar();
                }

            } else if (op == 11) {

                if (copia.isEmpty()) {
                    System.out.println("Nenhuma lista original salva");
                } else {
                    System.out.println("Lista original:");
                    for (int n : copia) {
                        System.out.println(n);
                    }
                }

            } else if (op == 0) {
                System.out.println("Encerrando...");

            } else {
                System.out.println("Opção inválida");
            }
        }

       
    }
}