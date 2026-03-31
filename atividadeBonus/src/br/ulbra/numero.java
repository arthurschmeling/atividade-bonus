
package br.ulbra;

import java.util.ArrayList;
import java.util.Collections;

public class numero {
private ArrayList<Integer> lista;

public numero() {
        lista = new ArrayList<>();
    }

    public void adicionar(int n) {
        lista.add(n);
        System.out.println("Número adicionado!");
    }

    public void listar() {
        if (lista.isEmpty()) {
            System.out.println("Lista vazia");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                System.out.println("[" + i + "] " + lista.get(i));
            }
        }
    }

    public void listarPares() {
        for (int n : lista) {
            if (n % 2 == 0) {
                System.out.println(n);
            }
        }
    }

    public void listarImpares() {
        for (int n : lista) {
            if (n % 2 != 0) {
                System.out.println(n);
            }
        }
    }

    public void atualizar(int indice, int novoValor) {
        if (indice >= 0 && indice < lista.size()) {
            lista.set(indice, novoValor);
            System.out.println("Atualizado!");
        } else {
            System.out.println("Índice inválido");
        }
    }

    public void remover(int indice) {
        if (indice >= 0 && indice < lista.size()) {
            lista.remove(indice);
            System.out.println("Removido!");
        } else {
            System.out.println("Índice inválido");
        }
    }

    public void buscar(int valor) {
        if (lista.contains(valor)) {
            System.out.println("Número encontrado");
        } else {
            System.out.println("Número não encontrado");
        }
    }

    public void media() {
        if (lista.isEmpty()) {
            System.out.println("Lista vazia");
        } else {
            double soma = 0;
            for (int n : lista) {
                soma += n;
            }
            System.out.println("Média: " + (soma / lista.size()));
        }
    }

    public void maxMin() {
        if (lista.isEmpty()) {
            System.out.println("Lista vazia");
        } else {
            int max = Collections.max(lista);
            int min = Collections.min(lista);
            System.out.println("Maior: " + max);
            System.out.println("Menor: " + min);
        }
    }

    public void ordenarCrescente() {
        Collections.sort(lista);
        System.out.println("Ordenado crescente");
    }

    public void ordenarDecrescente() {
        Collections.sort(lista);
        Collections.reverse(lista);
        System.out.println("Ordenado decrescente");
    }

    public ArrayList<Integer> getLista() {
        return lista;
    }
}