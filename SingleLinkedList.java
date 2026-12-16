class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SingleLinkedList {
    protected Node head;

    public boolean isEmpty() {
        return head == null;
    }

    // Insert Depan
    public void insertDepan(int data) {
        Node baru = new Node(data);
        baru.next = head;
        head = baru;
    }

    // Insert Tengah
    public void insertTengah(int data, int posisi) {
        if (posisi <= 1 || head == null) {
            insertDepan(data);
            return;
        }
        Node temp = head;
        for (int i = 1; i < posisi - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        Node baru = new Node(data);
        baru.next = temp.next;
        temp.next = baru;
    }

    // Insert Belakang
    public void insertBelakang(int data) {
        Node baru = new Node(data);
        if (head == null) {
            head = baru;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = baru;
    }

    // Delete Depan
    public int deleteDepan() {
        if (head == null) {
            throw new RuntimeException("List kosong!");
        }
        int nilai = head.data;
        head = head.next;
        return nilai;
    }

    // Delete Tengah
    public int deleteTengah(int posisi) {
        if (head == null) {
            throw new RuntimeException("List kosong!");
        }
        if (posisi <= 1) {
            return deleteDepan();
        }
        Node temp = head;
        for (int i = 1; i < posisi - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        if (temp.next == null) {
            throw new RuntimeException("Posisi tidak ditemukan!");
        }
        int nilai = temp.next.data;
        temp.next = temp.next.next;
        return nilai;
    }

    // Delete Belakang
    public int deleteBelakang() {
        if (head == null) {
            throw new RuntimeException("List kosong!");
        }
        if (head.next == null) {
            int nilai = head.data;
            head = null;
            return nilai;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        int nilai = temp.next.data;
        temp.next = null;
        return nilai;
    }

    // Ambil nilai terdepan (untuk Stack & Queue)
    public int getDepan() {
        if (head == null) {
            throw new RuntimeException("List kosong!");
        }
        return head.data;
    }

    // Cetak Linked List
    public void cetakList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SingleLinkedList list = new SingleLinkedList();
        list.insertBelakang(10);
        list.insertBelakang(20);
        list.insertBelakang(30);
        list.insertBelakang(40);

        System.out.print("Awal            : ");
        list.cetakList();

        list.insertDepan(5);
        System.out.print("Insert Depan    : ");
        list.cetakList();

        list.insertTengah(25, 4);
        System.out.print("Insert Tengah   : ");
        list.cetakList();

        list.insertBelakang(50);
        System.out.print("Insert Belakang : ");
        list.cetakList();

        list.deleteDepan();
        System.out.print("Delete Depan    : ");
        list.cetakList();

        list.deleteTengah(3);
        System.out.print("Delete Tengah   : ");
        list.cetakList();

        list.deleteBelakang();
        System.out.print("Delete Belakang : ");
        list.cetakList();
    }
}