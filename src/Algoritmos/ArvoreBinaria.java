package Algoritmos;

public class ArvoreBinaria {

    class NoArvore {

        int oElemento;
        NoArvore esq, dir, pai;

        NoArvore (int novo){
            oElemento = novo;
            esq = dir = pai = null;
        }
    }

    private NoArvore raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public void inserir(int novo) {
        NoArvore novoNo = new NoArvore(novo);
        NoArvore anterior = null;
        NoArvore atual = raiz;

        while (atual != null) {
            anterior = atual;
            if (novo < atual.oElemento)
                atual = atual.esq;
            else
                atual = atual.dir;
        }

        if (raiz == null)
            raiz = novoNo;
        else if (novo < anterior.oElemento)
            anterior.esq = novoNo;
        else
            anterior.dir = novoNo;

        novoNo.pai = anterior;
    }

    public boolean procurar(int valor) {
        NoArvore atual = raiz;
        while (atual != null) {
            if (valor == atual.oElemento)
                return true;
            if (valor < atual.oElemento)
                atual = atual.esq;
            else
                atual = atual.dir;
        }
        return false;
    }

    public boolean eliminar(int valor) {
        NoArvore atual = raiz;
        NoArvore aApagar = null;
        NoArvore pai, filho;

        while (atual != null && atual.oElemento != valor) {
            if (valor < atual.oElemento)
                atual = atual.esq;
            else
                atual = atual.dir;
        }

        if (atual == null)
            return false;

        if (atual.esq == null || atual.dir == null)
            aApagar = atual;
        else
            aApagar = sucessor(atual);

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

        if (aApagar != atual)
            atual.oElemento = aApagar.oElemento;

        return true;
    }

    private NoArvore sucessor(NoArvore pos) {
        NoArvore atual = pos.dir;
        while (atual.esq != null)
            atual = atual.esq;
        return atual;
    }

    /*
     * DSW - DAY-STOUT-WARREN
     */

    private void rotacaoDireira(NoArvore pai, NoArvore filho) {
        NoArvore neto = filho.esq;
        NoArvore outro = neto.dir;

        neto.dir = filho;
        filho.esq = outro;
        pai.dir = neto;

        neto.pai = pai;
        filho.pai = neto;
        if (outro != null)
            outro.pai = filho;
    }

    private void rotacaoEsquerda(NoArvore pai, NoArvore filho) {
        NoArvore neto = filho.dir;
        NoArvore outro = neto.esq;

        neto.esq = filho;
        filho.dir = outro;
        pai.dir = neto;

        neto.pai = pai;
        filho.pai = neto;
        if (outro != null)
            outro.pai = filho;
    }

    private int treeToVine(NoArvore pseudo) {
        int totalNos = 0;
        NoArvore atual = pseudo.dir;

        while (atual != null){
            if (atual.esq != null){
                rotacaoDireira(pseudo, atual);
                atual = pseudo.dir;
            }else{
                pseudo = atual;
                atual = atual.dir;
                totalNos++;
            }
        }
        return totalNos;
    }

    private void vineToTree(NoArvore pseudo, int n) {
        int m = maiorPot2MenorIgual(n + 1) - 1;
        compressao(pseudo, n - m);

        while (m > 1){
            m = m/2;
            compressao(pseudo, m);
        }
    }

    private void compressao(NoArvore pseudo, int j) {
        NoArvore pai = pseudo;

        for (int i = 0; i < j; i++){
            NoArvore filho = pai.dir;
            rotacaoEsquerda(pai, filho);
            pai = pai.dir;
        }
    }

    private int maiorPot2MenorIgual(int x) {
        int p = 1;
        while (p * 2 <= x){
            p = p * 2;
        }
        return p;
    }

    public void balancear() {
        if (raiz == null || (raiz.esq == null && raiz.dir == null))
            return;

        NoArvore pseudo = new NoArvore(0);
        pseudo.dir = raiz;
        raiz.pai = pseudo;

        int n = treeToVine(pseudo);
        vineToTree(pseudo, n);

        raiz = pseudo.dir;
        raiz.pai = null;
    }
}
