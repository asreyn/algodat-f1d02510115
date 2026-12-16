public class CircularLinkedList extends SingleLinkedList {

    // Insert Depan
    @Override
    public void insertDepan(int data) {
        Node baru = new Node(data);
        if (head == null) {
            head = baru;
            baru.next = head;
            return;
        }
        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }
        baru.next = head;
        temp.next = baru;
        head = baru;
    }

    // Insert Tengah
    @Override
    public void insertTengah(int data, int posisi) {
        if (posisi <= 1 || head == null) {
            insertDepan(data);
            return;
        }
        Node temp = head;
        for (int i = 1; i < posisi - 1 && temp.next != head; i++) {
            temp = temp.next;
        }
        Node baru = new Node(data);
        baru.next = temp.next;
        temp.next = baru;
    }

    // Insert Belakang
    @Override
    public void insertBelakang(int data) {
        Node baru = new Node(data);
        if (head == null) {
            head = baru;
            baru.next = head;
            return;
        }
        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }
        temp.next = baru;
        baru.next = head;
    }

    // Delete Depan
    @Override
    public int deleteDepan() {
        if (head == null) {
            throw new RuntimeException("List kosong!");
        }
        int nilai = head.data;
        if (head.next == head) {
            head = null;
            return nilai;
        }
        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }
        head = head.next;
        temp.next = head;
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
        Node temp = head;
        for (int i = 1; i < posisi - 1 && temp.next != head; i++) {
            temp = temp.next;
        }
        if (temp.next == head) {
            throw new RuntimeException("Posisi tidak ditemukan!");
        }
        int nilai = temp.next.data;
        temp.next = temp.next.next;
        return nilai;
    }

    // Delete Belakang
    @Override
    public int deleteBelakang() {
        if (head == null) {
            throw new RuntimeException("List kosong!");
        }
        if (head.next == head) {
            int nilai = head.data;
            head = null;
            return nilai;
        }
        Node temp = head;
        while (temp.next.next != head) {
            temp = temp.next;
        }
        int nilai = temp.next.data;
        temp.next = head;
        return nilai;
    }

    // Cetak Circular Linked List
    @Override
    public void cetakList() {
        if (head == null) {
            System.out.println("List kosong");
            return;
        }
        Node temp = head;
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(kembali ke " + head.data + ")");
    }

    public static void main(String[] args) {
        CircularLinkedList clist = new CircularLinkedList();
        clist.insertBelakang(10);
        clist.insertBelakang(20);
        clist.insertBelakang(30);
        clist.insertBelakang(40);

        System.out.print("Awal            : ");
        clist.cetakList();

        clist.insertDepan(5);
        System.out.print("Insert Depan    : ");
        clist.cetakList();

        clist.insertTengah(25, 4);
        System.out.print("Insert Tengah   : ");
        clist.cetakList();

        clist.insertBelakang(50);
        System.out.print("Insert Belakang : ");
        clist.cetakList();

        clist.deleteDepan();
        System.out.print("Delete Depan    : ");
        clist.cetakList();

        clist.deleteTengah(3);
        System.out.print("Delete Tengah   : ");
        clist.cetakList();

        clist.deleteBelakang();
        System.out.print("Delete Belakang : ");
        clist.cetakList();
    }
}