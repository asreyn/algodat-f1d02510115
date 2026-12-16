public class Graph {
    private int jumlahVertex;
    private String[] label;
    private int[][] adjMatrix;
    private boolean berarah;
    private static final int INF = 999999;

    public Graph(int jumlahVertex, boolean berarah) {
        this.jumlahVertex = jumlahVertex;
        this.berarah = berarah;
        this.label = new String[jumlahVertex];
        this.adjMatrix = new int[jumlahVertex][jumlahVertex];

        for (int i = 0; i < jumlahVertex; i++) {
            this.label[i] = String.valueOf((char) ('A' + i));
        }
    }

    public Graph(String[] label, boolean berarah) {
        this.jumlahVertex = label.length;
        this.berarah = berarah;
        this.label = label;
        this.adjMatrix = new int[jumlahVertex][jumlahVertex];
    }

    public void addEdge(int asal, int tujuan) {
        addEdge(asal, tujuan, 1);
    }

    public void addEdge(int asal, int tujuan, int bobot) {
        if (asal < 0 || asal >= jumlahVertex || tujuan < 0 || tujuan >= jumlahVertex) {
            throw new IllegalArgumentException("Indeks vertex tidak valid!");
        }
        adjMatrix[asal][tujuan] = bobot;
        if (!berarah) {
            adjMatrix[tujuan][asal] = bobot;
        }
    }

    public void cetakMatriks() {
        System.out.println("=== Adjacency Matrix ===");
        System.out.print("    ");
        for (int i = 0; i < jumlahVertex; i++) {
            System.out.printf("%4s", label[i]);
        }
        System.out.println();

        for (int i = 0; i < jumlahVertex; i++) {
            System.out.printf("%4s", label[i]);
            for (int j = 0; j < jumlahVertex; j++) {
                System.out.printf("%4d", adjMatrix[i][j]);
            }
            System.out.println();
        }
    }

    // DFS - REKURSIF
    public void dfsRekursif(int mulai) {
        boolean[] dikunjungi = new boolean[jumlahVertex];
        System.out.print("DFS (Rekursif) : ");
        prosesDfs(mulai, dikunjungi);
        System.out.println();
    }

    private void prosesDfs(int v, boolean[] dikunjungi) {
        dikunjungi[v] = true;
        System.out.print(label[v] + " ");

        for (int i = 0; i < jumlahVertex; i++) {
            if (adjMatrix[v][i] > 0 && !dikunjungi[i]) {
                prosesDfs(i, dikunjungi);
            }
        }
    }

    // DFS - STACK
    public void dfsStack(int mulai) {
        boolean[] dikunjungi = new boolean[jumlahVertex];
        Stack stack = new Stack();

        stack.push(mulai);
        System.out.print("DFS (Stack)    : ");

        while (!stack.isEmpty()) {
            int saatIni = stack.pop();

            if (!dikunjungi[saatIni]) {
                dikunjungi[saatIni] = true;
                System.out.print(label[saatIni] + " ");

                // Push dari indeks terbesar agar urutan kunjungan sama dengan rekursif
                for (int i = jumlahVertex - 1; i >= 0; i--) {
                    if (adjMatrix[saatIni][i] > 0 && !dikunjungi[i]) {
                        stack.push(i);
                    }
                }
            }
        }
        System.out.println();
    }

    // BFS - QUEUE
    public void bfs(int mulai) {
        boolean[] dikunjungi = new boolean[jumlahVertex];
        Queue queue = new Queue();

        dikunjungi[mulai] = true;
        queue.enqueue(mulai);

        System.out.print("BFS (Queue)    : ");
        while (!queue.isEmpty()) {
            int saatIni = queue.dequeue();
            System.out.print(label[saatIni] + " ");

            for (int i = 0; i < jumlahVertex; i++) {
                if (adjMatrix[saatIni][i] > 0 && !dikunjungi[i]) {
                    dikunjungi[i] = true;
                    queue.enqueue(i);
                }
            }
        }
        System.out.println();
    }


    // MINIMUM SPANNING TREE ( PRIM )
    public void mstPrim(int mulai) {
        boolean[] dalamMST = new boolean[jumlahVertex];
        int[] kunci = new int[jumlahVertex];
        int[] induk = new int[jumlahVertex];

        for (int i = 0; i < jumlahVertex; i++) {
            kunci[i] = INF;
            induk[i] = -1;
        }
        kunci[mulai] = 0;

        for (int hitung = 0; hitung < jumlahVertex - 1; hitung++) {
            int u = cariMinimum(kunci, dalamMST);
            if (u == -1) break;
            dalamMST[u] = true;

            for (int v = 0; v < jumlahVertex; v++) {
                if (adjMatrix[u][v] > 0 && !dalamMST[v] && adjMatrix[u][v] < kunci[v]) {
                    induk[v] = u;
                    kunci[v] = adjMatrix[u][v];
                }
            }
        }

        int totalBobot = 0;
        System.out.println("=== Minimum Spanning Tree (Prim) ===");
        for (int i = 0; i < jumlahVertex; i++) {
            if (induk[i] != -1) {
                System.out.println(label[induk[i]] + " - " + label[i] + " (bobot: " + adjMatrix[induk[i]][i] + ")");
                totalBobot += adjMatrix[induk[i]][i];
            }
        }
        System.out.println("Total Bobot MST: " + totalBobot);
    }


    // DJIKSTRA
    public void shortestPathDijkstra(int asal) {
        boolean[] selesai = new boolean[jumlahVertex];
        int[] jarak = new int[jumlahVertex];
        int[] sebelumnya = new int[jumlahVertex];

        for (int i = 0; i < jumlahVertex; i++) {
            jarak[i] = INF;
            sebelumnya[i] = -1;
        }
        jarak[asal] = 0;

        for (int hitung = 0; hitung < jumlahVertex - 1; hitung++) {
            int u = cariMinimum(jarak, selesai);
            if (u == -1) break;
            selesai[u] = true;

            for (int v = 0; v < jumlahVertex; v++) {
                if (adjMatrix[u][v] > 0 && !selesai[v] && jarak[u] != INF) {
                    int jarakBaru = jarak[u] + adjMatrix[u][v];
                    if (jarakBaru < jarak[v]) {
                        jarak[v] = jarakBaru;
                        sebelumnya[v] = u;
                    }
                }
            }
        }

        System.out.println("=== Shortest Path (Dijkstra dari " + label[asal] + ") ===");
        for (int i = 0; i < jumlahVertex; i++) {
            System.out.print(label[asal] + " -> " + label[i] + " : ");
            if (jarak[i] == INF) {
                System.out.println("Tidak terjangkau");
            } else {
                System.out.print("jarak = " + jarak[i] + " | jalur = ");
                cetakJalur(sebelumnya, i);
                System.out.println();
            }
        }
    }

    private int cariMinimum(int[] nilai, boolean[] sudah) {
        int min = INF;
        int indeksMin = -1;

        for (int i = 0; i < jumlahVertex; i++) {
            if (!sudah[i] && nilai[i] < min) {
                min = nilai[i];
                indeksMin = i;
            }
        }
        return indeksMin;
    }

    private void cetakJalur(int[] sebelumnya, int tujuan) {
        if (sebelumnya[tujuan] == -1) {
            System.out.print(label[tujuan]);
            return;
        }
        cetakJalur(sebelumnya, sebelumnya[tujuan]);
        System.out.print(" -> " + label[tujuan]);
    }

    public static void main(String[] args) {
        // Contoh Weighted Undirected Graph (6 vertex: A - F)
        String[] simpul = {"A", "B", "C", "D", "E", "F"};
        Graph g = new Graph(simpul, false);

        g.addEdge(0, 1, 4); // A - B
        g.addEdge(0, 2, 2); // A - C
        g.addEdge(1, 2, 1); // B - C
        g.addEdge(1, 3, 5); // B - D
        g.addEdge(2, 3, 8); // C - D
        g.addEdge(2, 4, 10); // C - E
        g.addEdge(3, 4, 2); // D - E
        g.addEdge(3, 5, 6); // D - F
        g.addEdge(4, 5, 3); // E - F

        g.cetakMatriks();
        System.out.println();

        g.dfsRekursif(0);
        g.dfsStack(0);
        g.bfs(0);
        System.out.println();

        g.mstPrim(0);
        System.out.println();

        g.shortestPathDijkstra(0);
    }
}
