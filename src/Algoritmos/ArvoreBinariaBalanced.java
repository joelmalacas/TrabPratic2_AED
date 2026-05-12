package Algoritmos;

public class ArvoreBinariaBalanced {

    private TreeNode root;

    class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Inserir elementos
    public void AddElementos(int[] n) {
        for (int val : n) {
            root = inserir(root, val);
        }
        root = balanceTree(root);
    }

    private TreeNode inserir(TreeNode node, int val) {
        if (node == null) return new TreeNode(val);
        if (val < node.val) node.left = inserir(node.left, val);
        else if (val > node.val) node.right = inserir(node.right, val);
        return node;
    }

    // Procurar elemento - retorna tempo em nanosegundos
    public long procuraElemento(long val) {
        long inicio = System.nanoTime();
        procurarNo(root, val);
        return System.nanoTime() - inicio;
    }

    private TreeNode procurarNo(TreeNode node, long val) {
        if (node == null || node.val == val) return node;
        if (val < node.val) return procurarNo(node.left, val);
        return procurarNo(node.right, val);
    }

    // Eliminar elemento - retorna tempo em nanosegundos
    public long eliminar(long val) {
        long inicio = System.nanoTime();
        root = eliminarNo(root, val);
        root = balanceTree(root);
        return System.nanoTime() - inicio;
    }

    private TreeNode eliminarNo(TreeNode node, long val) {
        if (node == null) return null;
        if (val < node.val) node.left = eliminarNo(node.left, val);
        else if (val > node.val) node.right = eliminarNo(node.right, val);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            TreeNode min = encontrarMin(node.right);
            node.val = min.val;
            node.right = eliminarNo(node.right, min.val);
        }
        return node;
    }

    private TreeNode encontrarMin(TreeNode node) {
        while (node.left != null) node = node.left;
        return node;
    }

    // Converte a árvore numa "vine" (lista ligada ordenada usando os ponteiros right)
    public void treeToVine(TreeNode root) {
        TreeNode tail = root;
        TreeNode rest = tail.right;

        while (rest != null) {
            if (rest.left == null) {
                tail = rest;
                rest = rest.right;
            } else {
                TreeNode temp = rest.left;
                rest.left = temp.right;
                temp.right = rest;
                rest = temp;
                tail.right = temp;
            }
        }
    }

    // Converte a "vine" de volta para uma árvore balanceada
    public void vineToTree(TreeNode root, int size) {
        int leaves = size + 1 - (int) Math.pow(2, Math.floor(Math.log(size + 1) / Math.log(2)));
        compress(root, leaves);
        size = size - leaves;

        while (size > 1) {
            compress(root, size / 2);
            size = size / 2;
        }
    }

    // Realiza rotações à esquerda para comprimir a vine
    public void compress(TreeNode root, int count) {
        TreeNode scanner = root;

        for (int i = 1; i <= count; i++) {
            TreeNode child = scanner.right;
            scanner.right = child.right;
            scanner = scanner.right;
            child.right = scanner.left;
            scanner.left = child;
        }
    }

    // Balanceia a árvore usando o algoritmo DSW
    public TreeNode balanceTree(TreeNode root) {
        // Criar nó pseudo-raiz
        TreeNode pseudoRoot = new TreeNode(0);
        pseudoRoot.right = root;

        // Contar nós
        int size = contarNos(root);

        // Resetar para aplicar o algoritmo
        treeToVine(pseudoRoot);
        vineToTree(pseudoRoot, size);

        return pseudoRoot.right;
    }

    private int contarNos(TreeNode node) {
        if (node == null) return 0;
        return 1 + contarNos(node.left) + contarNos(node.right);
    }

    public void limpar() {
        root = null;
    }

    // Travessia in-order para verificar o resultado
    public void inOrder(TreeNode node) {
        if (node == null) return;
        inOrder(node.left);
        System.out.print(node.val + " ");
        inOrder(node.right);
    }
}