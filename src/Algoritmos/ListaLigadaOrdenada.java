package Algoritmos;

/**
 * Lista ligada simples mantida em ordem crescente.
 * A ordenação permite terminar a pesquisa antecipadamente.
 */
public class ListaLigadaOrdenada {

    class NoLista {

        int valor;
        NoLista proximo;

        public NoLista(int valor, NoLista proximo) {
            this.valor = valor;
            this.proximo = proximo;
        }
    }

    private NoLista cabeca;

    public ListaLigadaOrdenada() {
        this.cabeca = null;
    }

    /** Insere o valor na posição correta para manter a lista ordenada. */
    public void inserir(int valor) {
        NoLista atual = cabeca;

        if (cabeca == null || valor <= cabeca.valor) {
            cabeca = new NoLista(valor, cabeca);
            return;
        }

        while (atual.proximo != null && atual.proximo.valor < valor) {
            atual = atual.proximo;
        }

        atual.proximo = new NoLista(valor, atual.proximo);
    }

    /** Pesquisa o valor aproveitando a ordenação. */
    public boolean procurar(int valor) {
        NoLista atual = cabeca;
        while (atual != null && atual.valor <= valor) {
            if (atual.valor == valor)
                return true;
            atual = atual.proximo;
        }

        return false;
    }

    /** Remove o valor da lista mantendo a ordenação. */
    public boolean eliminar(int valor) {
        NoLista anterior = cabeca;

        if (cabeca == null) {
            return false;
        }

        if (cabeca.valor == valor) {
            cabeca = cabeca.proximo;
            return true;
        }

        while (anterior.proximo != null && anterior.proximo.valor < valor) {
            anterior = anterior.proximo;
        }

        if (anterior.proximo == null || anterior.proximo.valor != valor) {
            return false;
        }

        anterior.proximo = anterior.proximo.proximo;
        return true;
    }
}