import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static final int[] UKURAN = {100, 1000, 5000, 10000};
    static final int ULANG = 1000;

    public static void main(String[] args) {
        judul("1. DATA HARGA PRODUK TOKO ONLINE");
        DataGenerator.main(args);

        int[] data = buatData();
        pemanasan(data);

        ujiSorting(data);
        ujiSearching(data);
        cariManual(data);
    }

    static int[] buatData() {
        Random rand = new Random(42);
        int[] data = new int[10000];
        for (int i = 0; i < data.length; i++) {
            data[i] = 5000 + rand.nextInt(20000000 - 5000 + 1);
        }
        return data;
    }

    static void pemanasan(int[] data) {
        int[] kecil = Arrays.copyOf(data, 1000);
        for (int i = 0; i < 200; i++) {
            Sorting.insertionSort(kecil.clone());
            Sorting.mergeSort(kecil.clone(), 0, kecil.length - 1);
        }
        int[] urut = data.clone();
        Arrays.sort(urut);
        for (int i = 0; i < 2000; i++) {
            Searching.linearSearch(urut, urut[i]);
            Searching.interpolationSearch(urut, urut[i]);
        }
    }

    static void ujiSorting(int[] data) {
        judul("2. PENGUJIAN SORTING (harga termurah ke termahal)");

        int[] contoh = Arrays.copyOf(data, 10);
        System.out.println("Contoh 10 harga SEBELUM diurutkan:");
        System.out.println(Arrays.toString(contoh));
        Sorting.insertionSort(contoh);
        System.out.println("SESUDAH diurutkan:");
        System.out.println(Arrays.toString(contoh));

        System.out.println("\nRandom = acak | Ascending = sudah urut | Descending = urut terbalik");
        System.out.printf("%-15s %-7s %-11s %18s %15s%n",
                "Algoritma", "Ukuran", "Kondisi", "Rata-rata (ns)", "Perbandingan");
        garis();

        String[] kondisi = {"Random", "Ascending", "Descending"};
        for (int n : UKURAN) {
            int[] acak = Arrays.copyOf(data, n);
            int[] naik = acak.clone();
            Arrays.sort(naik);
            int[] turun = new int[n];
            for (int i = 0; i < n; i++) turun[i] = naik[n - 1 - i];
            int[][] semua = {acak, naik, turun};

            for (int k = 0; k < 3; k++) {
                barisSorting("Insertion Sort", true, n, kondisi[k], semua[k]);
                barisSorting("Merge Sort", false, n, kondisi[k], semua[k]);
            }
            garis();
        }
    }

    static void barisSorting(String nama, boolean insertion, int n, String kondisi,
                             int[] asal) {
        long total = 0;
        for (int u = 0; u < ULANG; u++) {
            int[] salinan = asal.clone(); // kembali ke kondisi awal
            Sorting.perbandingan = 0;
            long mulai = System.nanoTime();
            if (insertion) Sorting.insertionSort(salinan);
            else Sorting.mergeSort(salinan, 0, salinan.length - 1);
            total += System.nanoTime() - mulai;
        }
        System.out.printf("%-15s %-7d %-11s %,18d %,15d%n",
                nama, n, kondisi, total / ULANG, Sorting.perbandingan);
    }

    static void ujiSearching(int[] data) {
        judul("3. PENGUJIAN SEARCHING (mencari harga produk)");
        System.out.println("Data sudah diurutkan. Indeks dimulai dari 0. Indeks -1 = tidak ditemukan.\n");
        System.out.printf("%-21s %-7s %-16s %12s %7s %15s %13s%n",
                "Algoritma", "Ukuran", "Posisi target", "Target (Rp)", "Indeks",
                "Rata-rata (ns)", "Perbandingan");
        garis();

        String[] posisi = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};
        for (int n : UKURAN) {
            int[] urut = Arrays.copyOf(data, n);
            Arrays.sort(urut);
            // Harga yang tidak ada, tetapi masih di dalam rentang data
            int hilang = urut[n / 2] + 1;
            while (Searching.linearSearch(urut, hilang) != -1) hilang++;
            int[] target = {urut[0], urut[n / 2], urut[n - 1], hilang};

            for (int p = 0; p < 4; p++) {
                barisSearching("Linear Search", true, urut, posisi[p], target[p]);
                barisSearching("Interpolation Search", false, urut, posisi[p], target[p]);
            }
            garis();
        }
    }

    static void barisSearching(String nama, boolean linear, int[] data,
                               String posisi, int target) {
        long total = 0;
        int indeks = -1;
        for (int u = 0; u < ULANG; u++) {
            long mulai = System.nanoTime();
            indeks = linear ? Searching.linearSearch(data, target)
                    : Searching.interpolationSearch(data, target);
            total += System.nanoTime() - mulai;
        }
        System.out.printf("%-21s %-7d %-16s %,12d %7d %,15d %,13d%n",
                nama, data.length, posisi, target, indeks, total / ULANG,
                Searching.perbandingan);
    }

    static void cariManual(int[] data) {
        judul("4. COBA CARI HARGA SENDIRI");
        int[] urut = data.clone();
        Arrays.sort(urut);
        System.out.println("Contoh harga yang ada: " + urut[0] + ", " + urut[5000]);
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.print("\nMasukkan harga tanpa titik (0 = keluar): ");
            if (!input.hasNextInt()) {
                if (!input.hasNext()) break;
                input.next();
                System.out.println("Masukkan angka saja.");
                continue;
            }
            int target = input.nextInt();
            if (target == 0) break;

            hasil("Linear Search", Searching.linearSearch(urut, target));
            hasil("Interpolation Search", Searching.interpolationSearch(urut, target));
        }
        System.out.println("Program selesai.");
    }

    static void hasil(String nama, int indeks) {
        String pesan = indeks >= 0 ? "DITEMUKAN pada indeks " + indeks : "TIDAK DITEMUKAN";
        System.out.println(nama + ": " + pesan
                + " (" + Searching.perbandingan + " perbandingan)");
    }

    static void judul(String teks) {
        System.out.println("\n========== " + teks + " ==========");
    }

    static void garis() {
        System.out.println("-".repeat(97));
    }
}