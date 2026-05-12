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

    private No menorNo(No inicio) {
        if (inicio == null) return null;
        No actual = inicio;
        while (actual.esq != null)
            actual = actual.esq;
        return actual;
    }
}