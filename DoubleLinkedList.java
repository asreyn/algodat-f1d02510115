class DoubleNode extends Node {
    DoubleNode prev;

    DoubleNode(int data) {
        super(data);
        this.prev = null;
    }
}

public class DoubleLinkedList extends SingleLinkedList {

    // Insert Depan
    @Override
    public void insertDepan(int data) {
        DoubleNode baru = new DoubleNode(data);
        if (head != null) {
            baru.next = head;
            ((DoubleNode) head).prev = baru;
        }
        head = baru;
    }

    // Insert Tengah
    @Override
    public void insertTengah(int data, int posisi) {
        if (posisi <= 1 || head == null) {
            insertDepan(data);
            return;
        }
        DoubleNode temp = (DoubleNode) head;
        for (int i = 1; i < posisi - 1 && temp.next != null; i++) {
            temp = (DoubleNode) temp.next;
        }
        DoubleNode baru = new DoubleNode(data);
        baru.next = temp.next;
        baru.prev = temp;

        if (temp.next != null) {
            ((DoubleNode) temp.next).prev = baru;
        }
        temp.next = baru;
    }

    // Insert Belakang
    @Override
    public void insertBelakang(int data) {
        DoubleNode baru = new DoubleNode(data);
        if (head == null) {
            head = baru;
            return;
        }
        DoubleNode temp = (DoubleNode) head;
        while (temp.next != null) {
            temp = (DoubleNode) temp.next;
        }
        temp.next = baru;
        baru.prev = temp;
    }

    // Delete Depan
    @Override
    public int deleteDepan() {
        if (head == null) {
            throw new RuntimeException("List kosong!");
        }
        int nilai = head.data;
        if (head.next == null) {
            head = null;
        } else {
            head = head.next;
            ((DoubleNode) head).prev = null;
        }
        return nilai;
    }

    // Delete Tengah
    @Override
    public int deleteTengah(int posisi) {
        if (head == null) {
            throw new RuntimeException("List kosong!");
        }
        if (posisi <= 1) {
            return deleteDepan();
        }
        DoubleNode temp = (DoubleNode) head;
        for (int i = 1; i < posisi - 1 && temp.next != null; i++) {
            temp = (DoubleNode) temp.next;
        }
        if (temp.next == null) {
            throw new RuntimeException("Posisi tidak ditemukan!");
        }
        DoubleNode hapus = (DoubleNode) temp.next;
        temp.next = hapus.next;
        if (hapus.next != null) {
            ((DoubleNode) hapus.next).prev = temp;
        }
        return hapus.data;
    }

    // Delete Belakang
    @Override
    public int deleteBelakang() {
        if (head == null) {
            throw new RuntimeException("List kosong!");
        }
        if (head.next == null) {
            int nilai = head.data;
            head = null;
            return nilai;
        }
        DoubleNode temp = (DoubleNode) head;
        while (temp.next != null) {
            temp = (DoubleNode) temp.next;
        }
        int nilai = temp.data;
        temp.prev.next = null;
        return nilai;
    }

    // Cetak Maju dan Mundur
    @Override
    public void cetakList() {
        DoubleNode temp = (DoubleNode) head;
        DoubleNode tail = null;

        System.out.print("Maju   : ");
        while (temp != null) {
            System.out.print(temp.data + (temp.next != null ? " <-> " : ""));
            tail = temp;
            temp = (DoubleNode) temp.next;
        }

        System.out.print("\nMundur : ");
        while (tail != null) {
            System.out.print(tail.data + (tail.prev != null ? " <-> " : ""));
            tail = tail.prev;
        }
        System.out.println("\n");
    }

    public static void main(String[] args) {
        DoubleLinkedList dlist = new DoubleLinkedList();
        dlist.insertBelakang(10);
        dlist.insertBelakang(20);
        dlist.insertBelakang(30);
        dlist.insertBelakang(40);

        System.out.println("=== AWAL ===");
        dlist.cetakList();

        dlist.insertDepan(5);
        System.out.println("=== INSERT DEPAN (5) ===");
        dlist.cetakList();

        dlist.insertTengah(25, 4);
        System.out.println("=== INSERT TENGAH (25) ===");
        dlist.cetakList();

        dlist.insertBelakang(50);
        System.out.println("=== INSERT BELAKANG (50) ===");
        dlist.cetakList();

        dlist.deleteDepan();
        System.out.println("=== DELETE DEPAN ===");
        dlist.cetakList();

        dlist.deleteTengah(3);
        System.out.println("=== DELETE TENGAH ===");
        dlist.cetakList();

        dlist.deleteBelakang();
        System.out.println("=== DELETE BELAKANG ===");
        dlist.cetakList();
    }
}