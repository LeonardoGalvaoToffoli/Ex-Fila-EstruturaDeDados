package com.aula;

import com.aula.classe.FilaEncadeada;
import com.aula.classe.Lista;


public class Main6 {
  public static void main(String[] args) {
    FilaEncadeada<Lista.Cliente> fila = new FilaEncadeada<>();
    fila.enfileirar(new Lista.Cliente("Ana", 5));
    fila.enfileirar(new Lista.Cliente("Bruno", 8));
    fila.enfileirar(new Lista.Cliente("Carla", 4));
    fila.enfileirar(new Lista.Cliente("Daniel", 7));

    Lista.simularAtendimento(fila);
}

}
