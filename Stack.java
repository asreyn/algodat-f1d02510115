public class Stack extends SingleLinkedList {

    public void push(int data) {
        insertDepan(data);
    }

    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack kosong!");
        }
        return deleteDepan();
    }

    public int intip() {
        if (isEmpty()) {
            throw new RuntimeException("Stack kosong!");
        }
        return getDepan();
    }

    public void kosongkan() {
        while (!isEmpty()) {
            pop();
        }
    }

    public static void main(String[] args) {
        Stack t = new Stack();
        t.push(10);
        t.push(20);
        t.push(30);
        System.out.print("Isi Stack  : ");
        t.cetakList();

        System.out.println("Pop        : " + t.pop());
        System.out.println("Intip      : " + t.intip());
        System.out.print("Sisa Stack : ");
        t.cetakList();
    }
}