package Algoritmos;

public class ListaLigada {

    class NoLista {

        int valor;
        NoLista proximo;

        public NoLista(int valor, NoLista proximo) {
            this.valor = valor;
            this.proximo = proximo;
        }
    }

    private NoLista cabeca;

    public ListaLigada(){
        this.cabeca = null;
    }

    public void inserir (int valor){
        cabeca = new NoLista(valor, cabeca);
    }

    public boolean procurar (int valor){
        NoLista atual = cabeca;
        while (atual != null){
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

        while (anterior.proximo != null && anterior.proximo.valor != valor) {
            anterior = anterior.proximo;
        }

        if (anterior.proximo == null) {
            return false;
        }

        anterior.proximo = anterior.proximo.proximo;
        return true;
    }
}