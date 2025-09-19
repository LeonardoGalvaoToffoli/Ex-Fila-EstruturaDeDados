package com.aula;

import java.util.List;

import com.aula.classe.Lista;

public class Main8 {
      public static void main(String[] args) {
        int n = 10; // exemplo
        List<String> binarios = Lista.gerarBinarios(n);

        System.out.println("Números binários de 1 até " + n + ":");
        for (String b : binarios) {
            System.out.println(b);
        }
    }
}
