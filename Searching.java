public class Searching {
    private static int pembandingan;
    private static int penugasan;

    private static void resetHitung() {
        pembandingan = 0;
        penugasan = 0;
    }

    // Recursive Binary Search 
    public static int recursiveBinarySearch(int[] arr, int key, int lo, int hi) {
        pembandingan++; // cek lo <= hi
        if (lo > hi) {
            return -1;
        }

        int mid = (lo + hi) / 2;
        penugasan++;

        pembandingan++; // cek key == arr[mid]
        if (key == arr[mid]) {
            return mid;
        }

        pembandingan++; // cek key < arr[mid]
        if (key < arr[mid]) {
            return recursiveBinarySearch(arr, key, lo, mid - 1);
        } else {
            return recursiveBinarySearch(arr, key, mid + 1, hi);
        }
    }

    // Recursive Sequential Search
    public static int recursiveSequentialSearch(int[] arr, int key, int indeks) {
        pembandingan++; // cek indeks >= arr.length
        if (indeks >= arr.length) {
            return -1;
        }

        pembandingan++; // cek arr[indeks] == key
        if (arr[indeks] == key) {
            return indeks;
        }

        return recursiveSequentialSearch(arr, key, indeks + 1);
    }

    public static void cetakArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) { 
        int[] data = {61, 87, 154, 170, 275, 426, 503, 512, 612, 653, 765, 897, 908};
        int key = 512;

        System.out.print("Data : ");
        cetakArray(data);
        System.out.println("Cari : " + key + "\n");

        // Uji Recursive Binary Search
        resetHitung();
        int hasilBin = recursiveBinarySearch(data, key, 0, data.length - 1);
        System.out.println("=== Recursive Binary Search ===");
        System.out.println("Indeks ditemukan   : " + hasilBin);
        System.out.println("Jumlah pembandingan: " + pembandingan);
        System.out.println("Jumlah penugasan   : " + penugasan + "\n");

        // Uji Recursive Sequential Search
        resetHitung();
        int hasilSeq = recursiveSequentialSearch(data, key, 0);
        System.out.println("=== Recursive Sequential Search ===");
        System.out.println("Indeks ditemukan   : " + hasilSeq);
        System.out.println("Jumlah pembandingan: " + pembandingan);
        System.out.println("Jumlah penugasan   : " + penugasan);
    }
}
