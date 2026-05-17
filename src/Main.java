import Algoritmos.*;

public class Main {
    public static void main(String[] args) {
        //Instâncias
        Teste teste = new Teste();
        ListaLigada lista = new ListaLigada();
        ListaLigadaOrdenada listaOrdenada = new ListaLigadaOrdenada();
        ArvoreBinaria arvoreBinaria = new ArvoreBinaria();
        ArvoreBinaria arvoreDWS = new ArvoreBinaria();

        //Constante com o caminho do ficheiro
        final String CAMINHO = "numeros_teste.csv";

        //Ler o ficheiro & armazenar no vetor aux
        int[] n = Ficheiro.LerFicheiro(CAMINHO);

        //Adicionar os elementos
        teste.InserirElementos(lista, listaOrdenada, arvoreBinaria, arvoreDWS, n);

        //Elementos escolhidos a procurar/remover
        int[] escolhido = {-500000, -400000, -300000, -200000, -100000, 0, 100000, 200000, 300000, 400000, 500000};

        //Apagar o ficheiro export.csv
        Ficheiro.limparCSV("export.csv");

        //Balancear a árvore
        arvoreDWS.balancear();

        //Teste Ciclo Procura
        for (int i : escolhido) {
            String res = teste.procura(lista, listaOrdenada, arvoreBinaria, arvoreDWS ,i);

            //Colocar o resultado no ficheiro (Append)
            Ficheiro.exportarCSV(res, "export.csv");
        }

        //Teste Ciclo Eliminar
        for (int i : escolhido) {
            String res = teste.eliminar(lista, listaOrdenada, arvoreBinaria, arvoreDWS, i);

            //Colocar o resultado no ficheiro (Append)
            Ficheiro.exportarCSV(res, "export.csv");
        }

        System.out.println("Testes concluídos & exportados para o ficheiro export.csv");
    }
}
