package com.aula;

import com.aula.classe.FilaEncadeada;
import com.aula.classe.Lista;

public class Main5 {
  public static void main(String[] args) {
    FilaEncadeada<Integer> fila = new FilaEncadeada<>();
    fila.enfileirar(1);
    fila.enfileirar(2);
    fila.enfileirar(3);
    fila.enfileirar(2);
    fila.enfileirar(4);
    fila.enfileirar(3);
    fila.enfileirar(5);

    Lista.removerDuplicados(fila);

    while (!fila.vazia()) {
        System.out.print(fila.desenfileirar() + " ");
    }
}

}
