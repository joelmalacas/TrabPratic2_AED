package Algoritmos;

public class Teste {

    public Teste() {}

    public void LLDesordenada(ListaLigada lista, int[] n, int escolhido) {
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

        //Colocar o resultado no ficheiro (Append)
        Ficheiro.exportarCSV(resultado, "export.csv");

        //Limpar a lista
        lista.limpar();
    }

    public void LLOrdenada(ListaLigada lista, int[] n, int escolhido) {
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

        //Colocar o resultado no ficheiro (Append)
        Ficheiro.exportarCSV(resultado, "export.csv");

        //Limpar a lista
        lista.limpar();
    }

    public void ArvoreBin(ArvoreBinaria arvoreBinaria, int[] n, int escolhido) {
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

        //Colocar o resultado no ficheiro (Append)
        Ficheiro.exportarCSV(resultado, "export.csv");

        arvoreBinaria.limpar();
    }

    public void ArvoreBinBalanced(ArvoreBinariaBalanced arvoreBinariaBalanced, int[] n, int escolhido) {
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

        //Colocar o resultado no ficheiro (Append)
        Ficheiro.exportarCSV(resultado, "export.csv");

        arvoreBinariaBalanced.limpar();
    }

}
