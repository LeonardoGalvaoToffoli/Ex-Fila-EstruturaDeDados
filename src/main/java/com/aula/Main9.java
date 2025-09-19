package com.aula;

import com.aula.classe.FilaEncadeada;
import com.aula.classe.Lista;

public class Main9 {
  public static void main(String[] args) {
        FilaEncadeada<Integer> filaA = new FilaEncadeada<>();
        FilaEncadeada<Integer> filaB = new FilaEncadeada<>();

        filaA.enfileirar(1);
        filaA.enfileirar(4);
        filaA.enfileirar(6);

        filaB.enfileirar(2);
        filaB.enfileirar(3);
        filaB.enfileirar(7);
        filaB.enfileirar(8);

        FilaEncadeada<Integer> filaC = Lista.mesclarFilasOrdenadas(filaA, filaB);

        System.out.println("Fila resultante:");
        while (!filaC.vazia()) {
            System.out.print(filaC.desenfileirar() + " ");
        }
    }
}
