import Algoritmos.Ficheiro;
import Algoritmos.ListaLigada;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Instâncias
        ListaLigada lista = new ListaLigada();

        //Constante com o caminho do ficheiro
        final String CAMINHO = "numeros_teste.csv";

        //Ler o ficheiro
        int[] n = Ficheiro.LerFicheiro(CAMINHO);

        //Elemento escolhido a procurar/remover
        int escolhido = 2003;

        //Teste da lista ligada (Desordenada)
        testeLLDesordenada(lista, n, escolhido);
        //Teste da lista ligada (Ordenada)
        testeLLOrdenada(lista, n, escolhido);
    }

    private static void testeLLDesordenada(ListaLigada lista, int[] n, int escolhido) {
        //Colocar os números no array na lista
        for (int i = 0; i < n.length; i++) {
            lista.inserir(n[i], i);
        }

        //Procurar o elemento
        long resProcura = lista.procura(escolhido);

        //Remover o elemento
        int pos = lista.procurar(escolhido);
        long resRetirar = lista.retirar(pos);

        //Output's
        System.out.println("=====Lista Ligada Desordenada=====");
        System.out.println("Procura com o elemento: (" + escolhido + ") --> " + resProcura + " ms ");
        System.out.println("Retirar com o elemento: (" + escolhido + ") --> " + (lista.tempoProcura + resRetirar) + " ms");

        //Limpar a lista
        lista.limpar();
    }

    private static void testeLLOrdenada(ListaLigada lista, int[] n, int escolhido) {
        //Colocar os números no array na lista
        for (int i = 0; i < n.length; i++) {
            lista.inserirOrdem(n[i]);
        }

        //Procurar o elemento
        long resProcura = lista.procura(escolhido);

        //Remover o elemento
        int pos = lista.procurar(escolhido);
        long resRetirar = lista.retirar(pos);

        //Output's
        System.out.println("\n=====Lista Ligada Ordenada=====");
        System.out.println("Procura com o elemento: (" + escolhido + ") --> " + resProcura + " ms ");
        System.out.println("Retirar com o elemento: (" + escolhido + ") --> " + (lista.tempoProcura + resRetirar) + " ms");

        //Limpar a lista
        lista.limpar();
    }
}