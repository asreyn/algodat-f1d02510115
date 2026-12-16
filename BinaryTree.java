class TreeNode {
    int element;
    TreeNode left;
    TreeNode right;

    TreeNode(int element) {
        this.element = element;
        this.left = null;
        this.right = null;
    }
}

public class BinaryTree {
    protected TreeNode root; 

    public void insert(int nilai) {
        root = insertRekursif(root, nilai);
    }

    private TreeNode insertRekursif(TreeNode saatIni, int nilai) {
        if (saatIni == null) {
            return new TreeNode(nilai);
        }
        if (nilai < saatIni.element) {
            saatIni.left = insertRekursif(saatIni.left, nilai);
        } else {
            saatIni.right = insertRekursif(saatIni.right, nilai);
        }
        return saatIni;
    }

    public void preOrder() {
        System.out.print("Pre-Order  : ");
        preOrderRekursif(root);
        System.out.println();
    }

    private void preOrderRekursif(TreeNode node) {
        if (node != null) {
            System.out.print(node.element + " ");
            preOrderRekursif(node.left);
            preOrderRekursif(node.right);
        }
    }

    public void inOrder() {
        System.out.print("In-Order   : ");
        inOrderRekursif(root);
        System.out.println();
    }

    private void inOrderRekursif(TreeNode node) {
        if (node != null) {
            inOrderRekursif(node.left);
            System.out.print(node.element + " ");
            inOrderRekursif(node.right);
        }
    }

    public void postOrder() {
        System.out.print("Post-Order : ");
        postOrderRekursif(root);
        System.out.println();
    }

    private void postOrderRekursif(TreeNode node) {
        if (node != null) {
            postOrderRekursif(node.left);
            postOrderRekursif(node.right);
            System.out.print(node.element + " ");
        }
    }

    public int size() {
        return hitungSize(root);
    }

    private int hitungSize(TreeNode node) {
        if (node == null) return 0;
        return 1 + hitungSize(node.left) + hitungSize(node.right);
    }

    public int height() {
        return hitungHeight(root);
    }

    private int hitungHeight(TreeNode node) {
        if (node == null) return 0;
        int tinggiKiri = hitungHeight(node.left);
        int tinggiKanan = hitungHeight(node.right);
        return 1 + (tinggiKiri > tinggiKanan ? tinggiKiri : tinggiKanan);
    }

    public boolean isComplete() {
        return cekComplete(root);
    }

    private boolean cekComplete(TreeNode node) {
        if (node == null) return true;
        return cekComplete(node.left) && cekComplete(node.right) &&
               (hitungHeight(node.left) == hitungHeight(node.right));
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        int[] data = {25, 57, 48, 37, 12, 92, 86, 33};

        for (int i = 0; i < data.length; i++) {
            tree.insert(data[i]);
        }

        tree.preOrder();
        tree.inOrder();
        tree.postOrder();

        System.out.println("\nSize Tree    : " + tree.size());
        System.out.println("Height Tree  : " + tree.height());
        System.out.println("Is Complete? : " + tree.isComplete());
    }
}