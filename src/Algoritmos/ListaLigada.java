package Algoritmos;

/**
 * Lista ligada simples sem ordenação.
 * A inserção é feita sempre na cabeça da lista — O(1).
 */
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

    /** Insere um novo valor no início da lista. */
    public void inserir (int valor){
        cabeca = new NoLista(valor, cabeca);
    }

    /** Percorre a lista à procura do valor e devolve true se encontrado. */
    public boolean procurar (int valor){
        NoLista atual = cabeca;
        while (atual != null){
            if (atual.valor == valor)
                return true;
            atual = atual.proximo;
        }

        return false;
    }

    /**
     * Remove a primeira ocorrência do valor.
     * Trata separadamente o caso em que o nó a remover é a cabeça.
     */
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