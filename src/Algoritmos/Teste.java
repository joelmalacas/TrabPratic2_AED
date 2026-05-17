package Algoritmos;

public class Teste {

    public Teste() {}

    public String procura(ListaLigada lista, ListaLigadaOrdenada listaligadaOrdenada, ArvoreBinaria arv, ArvoreBinaria arvDSW , int escolhido) {

        //======LISTA======
        long inicioLL = System.nanoTime();

        //Procurar o elemento
        lista.procurar(escolhido);

        long fimLL = System.nanoTime();
        //=====================

        //===LISTA ORDENADA====
        long inicioLLORD = System.nanoTime();

        listaligadaOrdenada.procurar(escolhido);

        long fimLLORD = System.nanoTime();
        //=====================

        //=====Arvore======
        long inicioArvore = System.nanoTime();

        arv.procurar(escolhido);

        long fimArvore = System.nanoTime();
        //=================

        //====Arvore DWS=====
        long inicioArvoreDSW = System.nanoTime();

        arvDSW.procurar(escolhido);

        long fimArvoreDSW = System.nanoTime();
        //===================

        //=====Aloca os tempos=====
        long tempoLL = fimLL - inicioLL;
        long tempoLLORD = fimLLORD - inicioLLORD;
        long tempoArvore = fimArvore - inicioArvore;
        long tempoArvoreDSW = fimArvoreDSW - inicioArvoreDSW;

        //Output
        String resultado = String.format(
                "=====Teste de Procura=====\n" +
                        "Elemento: %d\n" +
                        "Lista Ligada          --> %d ns\n" +
                        "Lista Ligada Ordenada --> %d ns\n" +
                        "Arvore Binaria        --> %d ns\n" +
                        "Arvore Binaria DWS    --> %d ns",
                escolhido,
                tempoLL,
                tempoLLORD,
                tempoArvore,
                tempoArvoreDSW
        );

        return resultado;
    }

    public String eliminar(ListaLigada lista, ListaLigadaOrdenada listaligadaOrdenada, ArvoreBinaria arv , ArvoreBinaria arvDSW ,int escolhido) {
        //======LISTA======
        long inicioLL = System.nanoTime();

        //Procurar o elemento
        lista.eliminar(escolhido);

        long fimLL = System.nanoTime();
        //=====================

        //===LISTA ORDENADA====
        long inicioLLORD = System.nanoTime();

        listaligadaOrdenada.eliminar(escolhido);

        long fimLLORD = System.nanoTime();
        //=====================

        //=====Arvore======
        long inicioArvore = System.nanoTime();

        arv.eliminar(escolhido);

        long fimArvore = System.nanoTime();
        //=================

        //====Arvore DWS=====
        long inicioArvoreDSW = System.nanoTime();

        arvDSW.eliminar(escolhido);

        long fimArvoreDSW = System.nanoTime();
        //===================

        //=====Aloca os tempos=====
        long tempoLL = fimLL - inicioLL;
        long tempoLLORD = fimLLORD - inicioLLORD;
        long tempoArvore = fimArvore - inicioArvore;
        long tempoArvoreDSW = fimArvoreDSW - inicioArvoreDSW;

        //Output
        String resultado = String.format(
                "=====Teste de Eliminação=====\n" +
                        "Elemento: %d\n" +
                        "Lista Ligada          --> %d ns\n" +
                        "Lista Ligada Ordenada --> %d ns\n" +
                        "Arvore Binaria        --> %d ns\n" +
                        "Arvore Binaria DWS    --> %d ns",
                escolhido,
                tempoLL,
                tempoLLORD,
                tempoArvore,
                tempoArvoreDSW
        );

        return resultado;
    }

    public void InserirElementos(ListaLigada lista, ListaLigadaOrdenada listaligadaOrdenada, ArvoreBinaria arv, ArvoreBinaria arvDSW , int[] n) {
        for (int i = 0; i < n.length; i++) {
            lista.inserir(n[i]);
            listaligadaOrdenada.inserir(n[i]);
            arv.inserir(n[i]);
            arvDSW.inserir(n[i]);
        }
    }
}
