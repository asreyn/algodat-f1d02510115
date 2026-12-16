public class Queue extends SingleLinkedList {

    public void enqueue(int data) {
        insertBelakang(data);
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue kosong!");
        }
        return deleteDepan();
    }

    public int depan() {
        if (isEmpty()) {
            throw new RuntimeException("Queue kosong!");
        }
        return getDepan();
    }

    public void kosongkan() {
        while (!isEmpty()) {
            dequeue();
        }
    }

    public static void main(String[] args) {
        Queue antrian = new Queue();
        antrian.enqueue(10);
        antrian.enqueue(20);
        antrian.enqueue(30);
        System.out.print("Isi Queue  : ");
        antrian.cetakList();

        System.out.println("Dequeue    : " + antrian.dequeue());
        System.out.println("Depan      : " + antrian.depan());
        System.out.print("Sisa Queue : ");
        antrian.cetakList();
    }
}