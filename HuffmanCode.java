class HuffmanNode extends TreeNode {
    char huruf;

    HuffmanNode(char huruf, int frekuensi) {
        super(frekuensi);
        this.huruf = huruf;
    }
}

public class HuffmanCode extends BinaryTree {
    private char[] daftarHuruf;
    private String[] daftarKode;
    private int jumlahUnik;

    public void bangunTree(String teks) {
        int[] freq = new int[256];
        for (int i = 0; i < teks.length(); i++) {
            freq[teks.charAt(i)]++;
        }

        HuffmanNode[] antrianNode = new HuffmanNode[256];
        int jumlahNode = 0;
        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) {
                antrianNode[jumlahNode++] = new HuffmanNode((char) i, freq[i]);
            }
        }

        jumlahUnik = jumlahNode;
        daftarHuruf = new char[jumlahUnik];
        daftarKode = new String[jumlahUnik];

        while (jumlahNode > 1) {
            urutkanNode(antrianNode, jumlahNode);

            HuffmanNode kiri = antrianNode[0];
            HuffmanNode kanan = antrianNode[1];

            HuffmanNode induk = new HuffmanNode('-', kiri.element + kanan.element);
            induk.left = kiri;
            induk.right = kanan;

            antrianNode[0] = induk;
            for (int i = 1; i < jumlahNode - 1; i++) {
                antrianNode[i] = antrianNode[i + 1];
            }
            jumlahNode--;
        }

        root = antrianNode[0];
        int[] indeks = {0};
        simpanKode((HuffmanNode) root, "", indeks);
    }

    private void urutkanNode(HuffmanNode[] arr, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j].element > arr[j + 1].element) {
                    HuffmanNode temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    private void simpanKode(HuffmanNode node, String kode, int[] indeks) {
        if (node == null) return;

        if (node.left == null && node.right == null) {
            daftarHuruf[indeks[0]] = node.huruf;
            daftarKode[indeks[0]] = kode.equals("") ? "0" : kode;
            indeks[0]++;
            return;
        }

        simpanKode((HuffmanNode) node.left, kode + "0", indeks);
        simpanKode((HuffmanNode) node.right, kode + "1", indeks);
    }

    public void cetakTabelKode() {
        System.out.println("Tabel Kode Huffman:");
        for (int i = 0; i < jumlahUnik; i++) {
            System.out.println("  '" + daftarHuruf[i] + "' : " + daftarKode[i]);
        }
    }

    public String encode(String teks) {
        String hasil = "";
        for (int i = 0; i < teks.length(); i++) {
            char c = teks.charAt(i);
            for (int j = 0; j < jumlahUnik; j++) {
                if (daftarHuruf[j] == c) {
                    hasil += daftarKode[j];
                    break;
                }
            }
        }
        return hasil;
    }

    public String decode(String biner) {
        String hasil = "";
        HuffmanNode saatIni = (HuffmanNode) root;

        for (int i = 0; i < biner.length(); i++) {
            char bit = biner.charAt(i);
            if (bit == '0') {
                saatIni = (HuffmanNode) saatIni.left;
            } else if (bit == '1') {
                saatIni = (HuffmanNode) saatIni.right;
            }

            if (saatIni.left == null && saatIni.right == null) {
                hasil += saatIni.huruf;
                saatIni = (HuffmanNode) root;
            }
        }
        return hasil;
    }

    public static void main(String[] args) {
        HuffmanCode huffman = new HuffmanCode();
        String teks = "INFORMATIKA";

        System.out.println("Teks Asli   : " + teks);
        huffman.bangunTree(teks);
        huffman.cetakTabelKode();

        String terkompresi = huffman.encode(teks);
        String dikembalikan = huffman.decode(terkompresi);

        System.out.println("\nHasil Encode : " + terkompresi);
        System.out.println("Hasil Decode : " + dikembalikan);
        System.out.println("Jumlah Node  : " + huffman.size());
        System.out.println("Tinggi Tree  : " + huffman.height());
    }
}