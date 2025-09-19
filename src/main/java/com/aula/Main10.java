package com.aula;

import com.aula.classe.FilaEncadeada;
import com.aula.classe.Lista;

public class Main10 {
  public static void main(String[] args) {
        FilaEncadeada<String> fila = new FilaEncadeada<>();

        fila.enfileirar("A");
        fila.enfileirar("B");
        fila.enfileirar("C");

        System.out.println("Fila original:");
        int tam = fila.tamanho();
        for (int i = 0; i < tam; i++) {
            String v = fila.desenfileirar();
            System.out.print(v + " ");
            fila.enfileirar(v); // reconstroi para teste
        }

        Lista.espelharFila(fila);

        System.out.println("\n\nFila espelhada:");
        while (!fila.vazia()) {
            System.out.print(fila.desenfileirar() + " ");
        }
    }
}
