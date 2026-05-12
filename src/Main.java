import Algoritmos.ArvoreBinaria;
import Algoritmos.ArvoreBinariaBalanced;
import Algoritmos.Ficheiro;
import Algoritmos.ListaLigada;

public class Main {
    public static void main(String[] args) {
        //Instâncias
        ListaLigada lista = new ListaLigada();
        ArvoreBinaria arvoreBinaria = new ArvoreBinaria();
        ArvoreBinariaBalanced arvoreBinariaBalanced = new ArvoreBinariaBalanced();

        //Constante com o caminho do ficheiro
        final String CAMINHO = "numeros_teste.csv";

        //Ler o ficheiro & armazenar no vetor aux
        int[] n = Ficheiro.LerFicheiro(CAMINHO);

        //Elementos escolhidos a procurar/remover
        int[] escolhido = {-500000, -400000, -300000, -200000, -100000, 0, 100000, 200000, 300000, 400000, 500000};

        //Apagar o ficheiro export.csv
        Ficheiro.limparCSV("export.csv");

        for (int i : escolhido) {
            //Testes da lista ligada (Ordenada) & (Desordenada)
            testeLLOrdenada(lista, n, i);
            testeLLDesordenada(lista, n, i);

            //Teste da Árvore binária
            testeArvoreBin(arvoreBinaria, n, i);

            //Teste da Árvore binária balanced
            testeArvoreBinBalanced(arvoreBinariaBalanced, n, i);
        }

        System.out.println("Testes concluídos & exportados para o ficheiro export.csv");
    }

    private static void testeLLDesordenada(ListaLigada lista, int[] n, int escolhido) {
        //Colocar os números no array na lista
        for (int i = 0; i < n.length; i++) {
            lista.inserir(n[i], i);
        }

        //Procurar o elemento
        lista.procurar(escolhido);
        long resProcura = lista.tempoProcura;

        //Remover o elemento
        int pos = lista.procurar(escolhido);
        long resRetirar = lista.retirar(pos);

        //Output's
        String resultado = String.format(
                "=====Lista Ligada Desordenada=====\nProcura com o elemento: (%s) --> %s ns \nRetirar com o elemento: (%s) --> %s ns",
                escolhido, resProcura, escolhido, (lista.tempoProcura + resRetirar)
        );

        Ficheiro.exportarCSV(resultado, "export.csv");

        //Limpar a lista
        lista.limpar();
    }

    private static void testeLLOrdenada(ListaLigada lista, int[] n, int escolhido) {
        //Colocar os números no array na lista
        for (int i = 0; i < n.length; i++) {
            lista.inserirOrdem(n[i]);
        }

        //Procurar o elemento
        lista.procurar(escolhido);
        long resProcura = lista.tempoProcura;

        //Remover o elemento
        int pos = lista.procurar(escolhido);
        long resRetirar = lista.retirar(pos);

        //Output's
        String resultado = String.format(
                "\n=====Lista Ligada Ordenada=====" +
                        "\nProcura com o elemento: (%s) --> %s ns " +
                        "\nRetirar com o elemento: (%s) --> %s ns",
                escolhido, resProcura, escolhido, (lista.tempoProcura + resRetirar)
        );

        Ficheiro.exportarCSV(resultado, "export.csv");

        //Limpar a lista
        lista.limpar();
    }

    private static void testeArvoreBin(ArvoreBinaria arvoreBinaria, int[] n, int escolhido) {
        //Inserir os elementos na árvore
        arvoreBinaria.AddElementos(n);

        //Procurar o elemento
        long resElem = arvoreBinaria.procuraElemento(escolhido);

        //Remover o elemento
        long resEliminar = arvoreBinaria.eliminar(escolhido);

        //Output's
        String resultado = String.format(
                "\n=====Árvore Binária=====\nProcura com o elemento: (%s) --> %s ns\nEliminar com o elemento: (%s) --> %s ns",
                escolhido, resElem, escolhido, resEliminar
        );

        Ficheiro.exportarCSV(resultado, "export.csv");

        arvoreBinaria.limpar();
    }

    private static void testeArvoreBinBalanced(ArvoreBinariaBalanced arvoreBinariaBalanced, int[] n, int escolhido) {
        //Inserir elementos na árvore
        arvoreBinariaBalanced.AddElementos(n);

        //Procurar o elemento
        long resElem = arvoreBinariaBalanced.procuraElemento(escolhido);

        //Eliminar o elemento
        long resEliminar = arvoreBinariaBalanced.eliminar(escolhido);

        //Output's
        String resultado = String.format(
                "\n=====Árvore Binária Balanceada=====\nProcura com o elemento: (%s) --> %s ns\nEliminar com o elemento: (%s) --> %s ns",
                escolhido, resElem, escolhido, resEliminar
        );

        Ficheiro.exportarCSV(resultado, "export.csv");

        arvoreBinariaBalanced.limpar();
    }
}