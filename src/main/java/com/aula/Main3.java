package com.aula;

import com.aula.classe.FilaEncadeada;
import com.aula.classe.Lista;

public class Main3 {
  public static void main(String[] args) {
    FilaEncadeada<Integer> A = new FilaEncadeada<>();
    FilaEncadeada<Integer> B = new FilaEncadeada<>();

    A.enfileirar(1);
    A.enfileirar(3);
    A.enfileirar(5);

    B.enfileirar(2);
    B.enfileirar(4);
    B.enfileirar(6);
    B.enfileirar(8);

    FilaEncadeada<Integer> C = Lista.intercalar(A, B);

    while (!C.vazia()) {
        System.out.print(C.desenfileirar() + " ");
    }

    System.out.println("\nFila A restaurada:");
    while (!A.vazia()) {
        System.out.print(A.desenfileirar() + " ");
    }

    System.out.println("\nFila B restaurada:");
    while (!B.vazia()) {
        System.out.print(B.desenfileirar() + " ");
    }

}

}
