package com.aula.classe;

import java.util.HashSet;
import java.util.Set;
import com.aula.iClasse.Fila;
import java.util.Stack;
import java.util.ArrayList;
import java.util.List;

public class Lista {
    public static void rotacionarEsquerda(Fila<Integer> fila, int k) {
    if (fila.vazia() || k <= 0) return;

    int n = fila.tamanho();
    k = k % n; 

      for (int i = 0; i < k; i++) {
        Integer valor = fila.desenfileirar(); 
        fila.enfileirar(valor);               
      }
  }
    public static void inverterPrimeirosK(Fila<Integer> fila, int k) {
    if (fila.vazia() || k <= 0 || k > fila.tamanho()) return;

    Stack<Integer> pilha = new Stack<>();

    for (int i = 0; i < k; i++) {
        pilha.push(fila.desenfileirar());
    }

    while (!pilha.isEmpty()) {
        fila.enfileirar(pilha.pop());
    }

    int resto = fila.tamanho() - k;
    for (int i = 0; i < resto; i++) {
        fila.enfileirar(fila.desenfileirar());
    }
  }
  public static FilaEncadeada<Integer> intercalar(FilaEncadeada<Integer> A, FilaEncadeada<Integer> B) {
    FilaEncadeada<Integer> C = new FilaEncadeada<>();

    int tamA = A.tamanho();
    int tamB = B.tamanho();

    int max = Math.max(tamA, tamB);

    for (int i = 0; i < max; i++) {
        if (i < tamA) {
            Integer valA = A.desenfileirar();
            C.enfileirar(valA);
            A.enfileirar(valA); 
        }
        if (i < tamB) {
            Integer valB = B.desenfileirar();
            C.enfileirar(valB);
            B.enfileirar(valB); 
        }
    }

    return C;
  }
  public static boolean filasIguais(FilaEncadeada<String> A, FilaEncadeada<String> B) {
    if (A.tamanho() != B.tamanho()) return false;

    boolean iguais = true;
    int n = A.tamanho();

    for (int i = 0; i < n; i++) {
        String valA = A.desenfileirar();
        String valB = B.desenfileirar();

        if (!valA.equals(valB)) {
            iguais = false;
        }

        A.enfileirar(valA);
        B.enfileirar(valB);
    }

    return iguais;
  }
  public static void removerDuplicados(FilaEncadeada<Integer> fila) {
    if (fila.vazia()) return;

    Set<Integer> vistos = new HashSet<>();
    int n = fila.tamanho();

    for (int i = 0; i < n; i++) {
        Integer val = fila.desenfileirar();
        if (!vistos.contains(val)) {
            fila.enfileirar(val);
            vistos.add(val);
        }
    }
  }
  public static class Cliente {
    String nome;
    int tempoAtendimento;

    public Cliente(String nome, int tempoAtendimento) {
        this.nome = nome;
        this.tempoAtendimento = tempoAtendimento;
    }
  }

  public static void simularAtendimento(FilaEncadeada<Cliente> fila) {
    if (fila.vazia()) {
        System.out.println("Nenhum cliente na fila.");
        return;
    }

    int totalClientes = fila.tamanho();
    int tempoTotal = 0;

    System.out.println("Ordem de atendimento:");

    while (!fila.vazia()) {
        Cliente c = fila.desenfileirar();
        System.out.println("- " + c.nome + " (tempo: " + c.tempoAtendimento + " min)");
        tempoTotal += c.tempoAtendimento;
    }

    double tempoMedio = (double) tempoTotal / totalClientes;
    System.out.println("\nTempo total: " + tempoTotal + " min");
    System.out.printf("Tempo médio por cliente: %.2f min\n", tempoMedio);
  }
  public static class Evento {
        private String nome;
        private int tempo;

        public Evento(String nome, int tempo) {
            this.nome = nome;
            this.tempo = tempo;
        }

        public String getNome() {
            return nome;
        }

        public int getTempo() {
            return tempo;
        }

        @Override
        public String toString() {
            return "(" + nome + ", " + tempo + ")";
        }
    }

    public static FilaEncadeada<Evento> mesclarFilas(FilaEncadeada<Evento> fila1, FilaEncadeada<Evento> fila2) {
        FilaEncadeada<Evento> resultado = new FilaEncadeada<>();

        while (!fila1.vazia() || !fila2.vazia()) {
            if (fila1.vazia()) {
                resultado.enfileirar(fila2.desenfileirar());
            } else if (fila2.vazia()) {
                resultado.enfileirar(fila1.desenfileirar());
            } else {
                Evento e1 = fila1.primeiro();
                Evento e2 = fila2.primeiro();

                if (e1.getTempo() < e2.getTempo()) {
                    resultado.enfileirar(fila1.desenfileirar());
                } else if (e1.getTempo() > e2.getTempo()) {
                    resultado.enfileirar(fila2.desenfileirar());
                } else { 
                    resultado.enfileirar(fila1.desenfileirar());
                    resultado.enfileirar(fila2.desenfileirar());
                }
            }
        }
        return resultado;
    }

    public static List<String> gerarBinarios(int n) {
        List<String> resultado = new ArrayList<>();
        FilaEncadeada<String> fila = new FilaEncadeada<>();

        fila.enfileirar("1");

        for (int i = 1; i <= n; i++) {
            String s = fila.desenfileirar();

            resultado.add(s);

            fila.enfileirar(s + "0");
            fila.enfileirar(s + "1");
        }

        return resultado;
    }

    public static FilaEncadeada<Integer> mesclarFilasOrdenadas(FilaEncadeada<Integer> filaA, FilaEncadeada<Integer> filaB) {
        FilaEncadeada<Integer> filaC = new FilaEncadeada<>();

        while (!filaA.vazia() && !filaB.vazia()) {
            if (filaA.primeiro() <= filaB.primeiro()) {
                filaC.enfileirar(filaA.desenfileirar());
            } else {
                filaC.enfileirar(filaB.desenfileirar());
            }
        }

        // despeja o que restou da filaA
        while (!filaA.vazia()) {
            filaC.enfileirar(filaA.desenfileirar());
        }

        // despeja o que restou da filaB
        while (!filaB.vazia()) {
            filaC.enfileirar(filaB.desenfileirar());
        }

        return filaC;
    }
    public static <T> void espelharFila(FilaEncadeada<T> fila) {
        int n = fila.tamanho();

        for (int i = 0; i < n; i++) {
            T item = fila.desenfileirar();

            // mantém na fila
            fila.enfileirar(item);

            // adiciona a cópia
            fila.enfileirar(item);
        }
    }
}
