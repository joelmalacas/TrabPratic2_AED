package Algoritmos;

public class ArvoreBinaria {

    private No raiz;
    private int nElems;
    private int i = 0;

    public ArvoreBinaria() {
        nElems = 0;
        raiz = null;
    }

    class No {
        int oElemento;
        No esq, dir, pai;

        No(int novo) {
            esq = null;
            dir = null;
            pai = null;
            oElemento = novo;
        }
    }

    public int getSize() {
        return this.nElems;
    }

    public int[] AddElementos(int[] n) {
        for (i = 0; i < n.length; i++) {
            inserir(n[i]);
        }
        return n;
    }

    public int[] printArrayOrdenado() {
        int[] resultado = new int[i];
        int i = 0;
        ArvoreBinaria.No proximo = menor();
        while (proximo != null) {
            resultado[i++] = proximo.oElemento;
            proximo = sucessor(proximo);
        }
        return resultado;
    }

    public void inserir(int novo) {
        No novoNo = new No(novo);
        No anterior = null;
        No actual = raiz;

        while (actual != null) {
            anterior = actual;
            if (novo > actual.oElemento)
                actual = actual.dir;
            else
                actual = actual.esq;
        }
        if (raiz == null)
            raiz = novoNo;
        else if (novo > anterior.oElemento)
            anterior.dir = novoNo;
        else
            anterior.esq = novoNo;
        novoNo.pai = anterior;
        nElems++;
    }

    public No procura(long x) {
        No actual = raiz;

        while (actual != null && actual.oElemento != x) {
            if (x > actual.oElemento)
                actual = actual.dir;
            else
                actual = actual.esq;
        }
        return actual;
    }

    public long procuraElemento(long x) {
        long inicio = System.nanoTime();
        No actual = procura(x);
        long fim = System.nanoTime();
        if (actual == null)
            return fim - inicio;
        return fim - inicio;
    }

    No menor() {
        if (raiz == null) return null;
        return menorNo(raiz);
    }

    public int maior() {
        if (raiz == null)
            throw new RuntimeException("Árvore vazia");
        return maiorNo(raiz).oElemento;
    }

    No sucessor(int valor) {
        No pos = procura(valor);
        return sucessor(pos);
    }

    No sucessor(No pos) {
        if (pos.dir != null)
            return menorNo(pos.dir);
        No actual = pos;
        No ancestral = actual.pai;
        while (ancestral != null && ancestral.dir == actual) {
            actual = ancestral;
            ancestral = ancestral.pai;
        }
        return ancestral;
    }

    public No predecessor(int valor) {
        No pos = procura(valor);
        return predecessor(pos);
    }

    public No predecessor(No pos) {
        if (pos.esq != null)
            return maiorNo(pos.esq);
        No actual = pos;
        No ancestral = actual.pai;
        while (ancestral != null && ancestral.esq == actual) {
            actual = ancestral;
            ancestral = ancestral.pai;
        }
        return ancestral;
    }

    public long eliminar(long x) {
        long inicio = System.nanoTime();

        No actual, aApagar, filho, pai;
        actual = procura(x);

        if (actual == null) {
            long fim = System.nanoTime();
            return fim - inicio;
        }

        if (actual.esq == null || actual.dir == null)
            aApagar = actual;
        else
            aApagar = sucessor(actual);

        if (aApagar.esq != null)
            filho = aApagar.esq;
        else
            filho = aApagar.dir;
        pai = aApagar.pai;

        if (filho != null)
            filho.pai = pai;
        if (pai == null)
            raiz = filho;
        else if (pai.esq == aApagar)
            pai.esq = filho;
        else
            pai.dir = filho;
        if (aApagar != actual)
            actual.oElemento = aApagar.oElemento;
        nElems--;

        long fim = System.nanoTime();

        return fim - inicio;
    }

    public void limpar() {
        raiz = null;
        nElems = 0;
    }

    public void listarOrdem() {
        listarOrdem(raiz);
    }

    private void listarOrdem(No no) {
        if (no == null) return;
        listarOrdem(no.esq);
        System.out.println(no.oElemento);
        listarOrdem(no.dir);
    }

    public void listarOrdemIterativa() {
        if (raiz == null) return;
        No proximo = menor();
        while (proximo != null) {
            System.out.println(proximo.oElemento);
            proximo = sucessor(proximo);
        }
    }

    private void listarPreOrdem(No no) {
        if (no == null) return;
        System.out.println(no.oElemento);
        listarPreOrdem(no.esq);
        listarPreOrdem(no.dir);
    }

    private void listarPosOrdem(No no) {
        if (no == null) return;
        listarPosOrdem(no.esq);
        listarPosOrdem(no.dir);
        System.out.println(no.oElemento);
    }

    private No menorNo(No inicio) {
        if (inicio == null) return null;
        No actual = inicio;
        while (actual.esq != null)
            actual = actual.esq;
        return actual;
    }

    public No maiorNo(No inicio) {
        if (inicio == null) return null;
        No actual = inicio;
        while (actual.dir != null)
            actual = actual.dir;
        return actual;
    }
}