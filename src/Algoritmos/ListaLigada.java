package Algoritmos;

public class ListaLigada {

    private No cabeca;
    private No cauda;
    public int nElementos;
    public long tempoProcura = 0;

    public ListaLigada() {
        cabeca = null;
        nElementos = 0;
    }

    @Override
    public String toString() {
        return "ListaLigada{" +
                "cabeca=" + cabeca +
                '}';
    }

    private class No {
        public Object item;
        public No prox;

        No( Object e ) {
            item = e; // o item passa a ser o elemento
            prox = null; // o nó é inicializado com
            // prox a null (não há próximo)
        }
    }

    public void inserirCabeca( Object e ){
        No novoNo = new No( e );
        novoNo.prox = cabeca;
        cabeca = novoNo;
        nElementos++;
    }

    public void inserirCaudaPonteiro(Object e ) {
        No novoNo = new No( e );
        if( cabeca == null ) // lista vazia
            cabeca = novoNo;
        else
            cauda.prox = novoNo;
        cauda = novoNo;
        nElementos++;
    }

    public void inserirCauda( Object e ){
        No novoNo = new No( e );
        if( cabeca == null ) {
            cabeca = novoNo;
            nElementos++;
            return;
        }
        No ultimo = cabeca;
        while( ultimo.prox != null )
            ultimo = ultimo.prox;
        ultimo.prox = novoNo;
        nElementos++;
    }

    public void inserirOrdem(Comparable c) {
        No novoNo = new No(c);
        No actual = cabeca;
        No anterior = null;

        while (actual != null && c.compareTo(actual.item) > 0) {
            anterior = actual;
            actual = actual.prox;
        }

        novoNo.prox = actual;
        if (anterior == null)
            cabeca = novoNo;
        else
            anterior.prox = novoNo;

        nElementos++;
    }

    public void inserir( Object e, int idx ) {
        if( !eIndiceValido( idx ) )
            throw new ArrayIndexOutOfBoundsException( idx );
        No novoNo = new No( e );
        int posActual = 0;
        No actual = cabeca;
        No anterior = null;
        while( actual != null && posActual < idx ) {
            anterior = actual;
            actual = actual.prox;
            posActual++;
        }
        novoNo.prox = actual;
        if( anterior == null )
            cabeca = novoNo;
        else
            anterior.prox = novoNo;
        nElementos++;
    }

    private boolean eIndiceValido(int idx) {
        return idx>=0 && idx<=nElementos;
    }

    public int procurar( Object e ){

        long inicio = System.nanoTime();

        No actual = cabeca;
        int pos = 0;
        while( actual != null && !actual.item.equals( e ) ) {
            actual = actual.prox;
            pos++;
        }

        long fim = System.nanoTime();
        tempoProcura = fim - inicio;

        return actual == null ? -1 : pos;
    }

    public long retirar( int idx ){
        long inicio = System.nanoTime();

        if( idx == -1 || !eIndiceValido( idx ) )
            return 0;

        No actual = cabeca;
        No anterior = null;
        int pos = 0;
        while( actual != null && pos < idx ) {
            anterior = actual;
            actual = actual.prox;
            pos++;
        }

        if( actual == null ) return 0;

        if( anterior != null )
            anterior.prox = actual.prox;
        else
            cabeca = actual.prox;
        nElementos--;

        long fim = System.nanoTime();

        return fim - inicio;
    }

    public void limpar( ){
        cabeca = null;
        nElementos = 0;
    }

    public int procura( Object e ) {
        return procura( e, 0);
    }

    public int procura( Object e, int posIni ) {
        if( !eIndiceValido( posIni ) )
            throw new ArrayIndexOutOfBoundsException( posIni );
        No actual = cabeca;
        int pos = 0;
        while( pos < posIni ) { // ir até posição inicial
            actual = actual.prox;
            pos++;
        }
        while( actual != null && !actual.item.equals( e ) ) {
            pos++;
            actual = actual.prox;
        }
        return actual == null? -1: pos;
    }

    public void retirar( Object e ){
        // solução pouco eficaz!!!
        int idx = procura( e );
        if( idx != -1 )
            retirar( idx );
    }
}