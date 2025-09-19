package com.aula;

import com.aula.classe.FilaEncadeada;
import com.aula.classe.Lista;
import com.aula.classe.Lista.Evento;

public class Main7 {
  public static void main(String[] args) {
        FilaEncadeada<Evento> fila1 = new FilaEncadeada<>();
        FilaEncadeada<Evento> fila2 = new FilaEncadeada<>();

        fila1.enfileirar(new Evento("A", 1));
        fila1.enfileirar(new Evento("B", 3));
        fila1.enfileirar(new Evento("C", 5));

        fila2.enfileirar(new Evento("X", 2));
        fila2.enfileirar(new Evento("Y", 3));
        fila2.enfileirar(new Evento("Z", 6));

        FilaEncadeada<Evento> resultado = Lista.mesclarFilas(fila1, fila2);

        while (!resultado.vazia()) {
            System.out.println(resultado.desenfileirar());
        }
    }
}
