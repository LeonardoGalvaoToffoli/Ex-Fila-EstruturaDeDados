package com.aula;

import com.aula.classe.FilaEncadeada;
import com.aula.classe.Lista;

public class Main4 {
  public static void main(String[] args) {
    FilaEncadeada<String> f1 = new FilaEncadeada<>();
    FilaEncadeada<String> f2 = new FilaEncadeada<>();

    f1.enfileirar("A");
    f1.enfileirar("B");
    f1.enfileirar("C");

    f2.enfileirar("A");
    f2.enfileirar("B");
    f2.enfileirar("C");

    System.out.println(Lista.filasIguais(f1, f2));

    f2.desenfileirar();
    f2.enfileirar("X");

    System.out.println(Lista.filasIguais(f1, f2));

}

}
