public class KonversiEkspresi extends Stack {

    private boolean isOperand(char c) {
        return (c >= '0' && c <= '9') || (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    private int derajat(char op) {
        if (op == '^') return 3;
        if (op == '*' || op == '/') return 2;
        if (op == '+' || op == '-') return 1;
        return 0;
    }

    private int pangkat(int dasar, int eksponen) {
        int hasil = 1;
        for (int i = 0; i < eksponen; i++) {
            hasil *= dasar;
        }
        return hasil;
    }

    // Infix ke Postfix
    public String infixToPostfix(String infix) {
        kosongkan();
        String hasil = "";

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            if (c == ' ') continue;

            if (isOperand(c)) {
                hasil += c + " ";
            } else if (c == '(') {
                push(c);
            } else if (c == ')') {
                while (!isEmpty() && intip() != '(') {
                    hasil += (char) pop() + " ";
                }
                if (!isEmpty()) pop();
            } else {
                while (!isEmpty() && intip() != '(' &&
                       (derajat((char) intip()) > derajat(c) ||
                       (derajat((char) intip()) == derajat(c) && c != '^'))) {
                    hasil += (char) pop() + " ";
                }
                push(c);
            }
        }

        while (!isEmpty()) {
            hasil += (char) pop() + " ";
        }
        return hasil.trim();
    }

    // Infix ke Prefix
    public String infixToPrefix(String infix) {
        kosongkan();
        String balik = "";
        for (int i = infix.length() - 1; i >= 0; i--) {
            char c = infix.charAt(i);
            if (c == '(') balik += ')';
            else if (c == ')') balik += '(';
            else balik += c;
        }

        String sementara = "";
        for (int i = 0; i < balik.length(); i++) {
            char c = balik.charAt(i);
            if (c == ' ') continue;

            if (isOperand(c)) {
                sementara += c;
            } else if (c == '(') {
                push(c);
            } else if (c == ')') {
                while (!isEmpty() && intip() != '(') {
                    sementara += (char) pop();
                }
                if (!isEmpty()) pop();
            } else {
                while (!isEmpty() && intip() != '(' &&
                       (derajat((char) intip()) > derajat(c) ||
                       (derajat((char) intip()) == derajat(c) && c == '^'))) {
                    sementara += (char) pop();
                }
                push(c);
            }
        }
        while (!isEmpty()) {
            sementara += (char) pop();
        }

        String prefix = "";
        for (int i = sementara.length() - 1; i >= 0; i--) {
            prefix += sementara.charAt(i) + " ";
        }
        return prefix.trim();
    }

    // Evaluasi Postfix
    public int evaluasiPostfix(String postfix) {
        kosongkan();
        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);
            if (c == ' ') continue;

            if (c >= '0' && c <= '9') {
                push(c - '0');
            } else {
                int b = pop();
                int a = pop();
                switch (c) {
                    case '+': push(a + b); break;
                    case '-': push(a - b); break;
                    case '*': push(a * b); break;
                    case '/': push(a / b); break;
                    case '^': push(pangkat(a, b)); break;
                }
            }
        }
        return pop();
    }

    public static void main(String[] args) {
        KonversiEkspresi konv = new KonversiEkspresi();
        String soal1 = "6-(2+3)*3";
        String soal2 = "(A+B)*C";

        String postfix = konv.infixToPostfix(soal1);
        System.out.println("Infix   : " + soal1);
        System.out.println("Postfix : " + postfix);
        System.out.println("Prefix  : " + konv.infixToPrefix(soal1));
        System.out.println("Hasil   : " + konv.evaluasiPostfix(postfix));

        System.out.println("\nInfix   : " + soal2);
        System.out.println("Postfix : " + konv.infixToPostfix(soal2));
        System.out.println("Prefix  : " + konv.infixToPrefix(soal2));
    }
}