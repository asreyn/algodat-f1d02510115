public class Sorting {
    private int compare;
    private int exchange;

    private void resetHitung() {
        compare = 0;
        exchange = 0;
    }

    private boolean perluTukar(int a, int b, boolean ascending) {
        compare++;
        return ascending ? (a > b) : (a < b);
    }

    private void tukar(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        exchange++;
    }

    private void cetakArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    private void cetakHasil(String nama, int[] arr, boolean ascending) {
        String arah = ascending ? "Ascending (Kecil -> Besar)" : "Descending (Besar -> Kecil)";
        System.out.println(nama + " [" + arah + "]");
        System.out.print("  Hasil    : ");
        cetakArray(arr);
        System.out.println("  Compare  : " + compare + " | Exchange : " + exchange + "\n");
    }

    // Bubble Sort
    public void bubbleSort(int[] dataAsli, boolean ascending) {
        int[] arr = dataAsli.clone();
        resetHitung();
        int n = arr.length;
        boolean adaTukar = true;

        for (int pass = 0; pass < n - 1 && adaTukar; pass++) {
            adaTukar = false;
            for (int j = 0; j < n - 1 - pass; j++) {
                if (perluTukar(arr[j], arr[j + 1], ascending)) {
                    tukar(arr, j, j + 1);
                    adaTukar = true;
                }
            }
        }
        cetakHasil("Bubble Sort", arr, ascending);
    }

    // Straight Selection Sort
    public void selectionSort(int[] dataAsli, boolean ascending) {
        int[] arr = dataAsli.clone();
        resetHitung();
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int idxTarget = i;
            for (int j = i + 1; j < n; j++) {
                if (perluTukar(arr[idxTarget], arr[j], ascending)) {
                    idxTarget = j;
                }
            }
            if (idxTarget != i) {
                tukar(arr, i, idxTarget);
            }
        }
        cetakHasil("Selection Sort", arr, ascending);
    }

    // Simple Insertion Sort
    public void insertionSort(int[] dataAsli, boolean ascending) {
        int[] arr = dataAsli.clone();
        resetHitung();
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && perluTukar(arr[j], key, ascending)) {
                arr[j + 1] = arr[j];
                exchange++;
                j--;
            }
            arr[j + 1] = key;
        }
        cetakHasil("Insertion Sort", arr, ascending);
    }

    // Shell Sort 
    public void shellSort(int[] dataAsli, boolean ascending) {
        int[] arr = dataAsli.clone();
        resetHitung();
        int n = arr.length;
        int[] increments = {5, 3, 1};

        for (int span : increments) {
            for (int j = span; j < n; j++) {
                int y = arr[j];
                int k = j - span;
                while (k >= 0 && perluTukar(arr[k], y, ascending)) {
                    arr[k + span] = arr[k];
                    exchange++;
                    k -= span;
                }
                arr[k + span] = y;
            }
        }
        cetakHasil("Shell Sort", arr, ascending);
    }

    // Quick Sort
    public void quickSort(int[] dataAsli, boolean ascending) {
        int[] arr = dataAsli.clone();
        resetHitung();
        prosesQuick(arr, 0, arr.length - 1, ascending);
        cetakHasil("Quick Sort", arr, ascending);
    }

    private void prosesQuick(int[] arr, int lb, int ub, boolean ascending) {
        if (lb >= ub) return;
        int j = partisi(arr, lb, ub, ascending);
        prosesQuick(arr, lb, j - 1, ascending);
        prosesQuick(arr, j + 1, ub, ascending);
    }

    private int partisi(int[] arr, int lb, int ub, boolean ascending) {
        int pivot = arr[lb];
        int down = lb;
        int up = ub;

        while (down < up) {
            while (down < ub && !perluTukar(arr[down], pivot, ascending)) {
                down++;
            }
            while (perluTukar(arr[up], pivot, ascending)) {
                up--;
            }
            if (down < up) {
                tukar(arr, down, up);
            }
        }
        if (lb != up) {
            tukar(arr, lb, up);
        }
        return up;
    }

    // Merge Sort
    public void mergeSort(int[] dataAsli, boolean ascending) {
        int[] arr = dataAsli.clone();
        resetHitung();
        prosesMerge(arr, 0, arr.length - 1, ascending);
        cetakHasil("Merge Sort", arr, ascending);
    }

    private void prosesMerge(int[] arr, int kiri, int kanan, boolean ascending) {
        if (kiri >= kanan) return;
        int tengah = (kiri + kanan) / 2;
        prosesMerge(arr, kiri, tengah, ascending);
        prosesMerge(arr, tengah + 1, kanan, ascending);
        gabung(arr, kiri, tengah, kanan, ascending);
    }

    private void gabung(int[] arr, int kiri, int tengah, int kanan, boolean ascending) {
        int n1 = tengah - kiri + 1;
        int n2 = kanan - tengah;
        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[kiri + i];
        for (int j = 0; j < n2; j++) R[j] = arr[tengah + 1 + j];

        int i = 0, j = 0, k = kiri;
        while (i < n1 && j < n2) {
            if (!perluTukar(L[i], R[j], ascending)) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
            exchange++;
        }
        while (i < n1) {
            arr[k++] = L[i++];
            exchange++;
        }
        while (j < n2) {
            arr[k++] = R[j++];
            exchange++;
        }
    }

    public static void main(String[] args) {
        Sorting sort = new Sorting();
        int[] data = {25, 57, 48, 37, 12, 92, 86, 33}; // Data sesuai slide

        System.out.print("Data Awal : ");
        sort.cetakArray(data);
        System.out.println();

        System.out.println("=== ASCENDING (KECIL -> BESAR) ===");
        sort.bubbleSort(data, true);
        sort.selectionSort(data, true);
        sort.insertionSort(data, true);
        sort.shellSort(data, true);
        sort.quickSort(data, true);
        sort.mergeSort(data, true);

        System.out.println("=== DESCENDING (BESAR -> KECIL) ===");
        sort.bubbleSort(data, false);
        sort.selectionSort(data, false);
        sort.insertionSort(data, false);
        sort.shellSort(data, false);
        sort.quickSort(data, false);
        sort.mergeSort(data, false);
    }
}