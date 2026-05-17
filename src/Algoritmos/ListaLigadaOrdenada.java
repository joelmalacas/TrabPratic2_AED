package Algoritmos;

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

    public boolean procurar(int valor) {
        NoLista atual = cabeca;
        while (atual != null && atual.valor <= valor) {
            if (atual.valor == valor)
                return true;
            atual = atual.proximo;
        }

        return false;
    }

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
