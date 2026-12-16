public class ExpressionTree extends BinaryTree {

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    private int pangkat(int dasar, int eksponen) {
        int hasil = 1;
        for (int i = 0; i < eksponen; i++) {
            hasil *= dasar;
        }
        return hasil;
    }

    public void bangunDariPostfix(String postfix) {
        TreeNode[] stack = new TreeNode[postfix.length()];
        int top = -1;

        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);
            if (c == ' ') continue;

            if (!isOperator(c)) {
                stack[++top] = new TreeNode(c);
            } else {
                TreeNode nodeOperator = new TreeNode(c);
                nodeOperator.right = stack[top--];
                nodeOperator.left = stack[top--];
                stack[++top] = nodeOperator;
            }
        }
        root = stack[top];
    }

    @Override
    public void preOrder() {
        System.out.print("Prefix  (Pre-Order)  : ");
        cetakPreOrder(root);
        System.out.println();
    }

    private void cetakPreOrder(TreeNode node) {
        if (node != null) {
            System.out.print((char) node.element + " ");
            cetakPreOrder(node.left);
            cetakPreOrder(node.right);
        }
    }

    @Override
    public void inOrder() {
        System.out.print("Infix   (In-Order)   : ");
        cetakInOrder(root);
        System.out.println();
    }

    private void cetakInOrder(TreeNode node) {
        if (node != null) {
            char c = (char) node.element;
            if (isOperator(c)) System.out.print("(");
            cetakInOrder(node.left);
            System.out.print(c);
            cetakInOrder(node.right);
            if (isOperator(c)) System.out.print(")");
        }
    }

    @Override
    public void postOrder() {
        System.out.print("Postfix (Post-Order) : ");
        cetakPostOrder(root);
        System.out.println();
    }

    private void cetakPostOrder(TreeNode node) {
        if (node != null) {
            cetakPostOrder(node.left);
            cetakPostOrder(node.right);
            System.out.print((char) node.element + " ");
        }
    }

    public int evaluasi() {
        return evaluasiRekursif(root);
    }

    private int evaluasiRekursif(TreeNode node) {
        if (node == null) return 0;

        char c = (char) node.element;
        if (!isOperator(c)) {
            return c - '0';
        }

        int kiri = evaluasiRekursif(node.left);
        int kanan = evaluasiRekursif(node.right);

        switch (c) {
            case '+': return kiri + kanan;
            case '-': return kiri - kanan;
            case '*': return kiri * kanan;
            case '/': return kiri / kanan;
            case '^': return pangkat(kiri, kanan);
            default:  return 0;
        }
    }

    public static void main(String[] args) {
        KonversiEkspresi konv = new KonversiEkspresi();
        ExpressionTree expTree = new ExpressionTree();

        String soal = "6-(2+3)*3";
        String postfix = konv.infixToPostfix(soal);

        System.out.println("Ekspresi Awal        : " + soal);
        expTree.bangunDariPostfix(postfix);
        expTree.preOrder();
        expTree.inOrder();
        expTree.postOrder();

        System.out.println("Hasil Evaluasi       : " + expTree.evaluasi());
        System.out.println("Jumlah Node (size)   : " + expTree.size());
        System.out.println("Tinggi Tree (height) : " + expTree.height());
    }
}