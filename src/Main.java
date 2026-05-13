import Algoritmos.*;

public class Main {
    public static void main(String[] args) {
        //Instâncias
        Teste teste = new Teste();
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
            teste.LLOrdenada(lista, n, i);
            teste.LLDesordenada(lista, n, i);

            //Teste da Árvore binária
            teste.ArvoreBin(arvoreBinaria, n, i);

            //Teste da Árvore binária balanced
            teste.ArvoreBinBalanced(arvoreBinariaBalanced, n, i);
        }

        System.out.println("Testes concluídos & exportados para o ficheiro export.csv");
    }
}