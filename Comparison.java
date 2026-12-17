import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.Random;

public class Comparison {

    public static void main(String[] args) {
        ArrayOperations arrOps = new ArrayOperations();
        ArrayListOperations listOps = new ArrayListOperations();

        // =================================================================
        // BAGIAN 1: DEMO OPERASI DASAR (PERSIS SESUAI CONTOH OUTPUT)
        // =================================================================
        int[] sampleArr = {10, 20, 30, 40, 50};
        ArrayList<Integer> sampleList = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

        arrOps.traversal(sampleArr);
        listOps.traversal(sampleList);
        System.out.println();

        // Pencarian + Ukur Waktu Eksekusi
        int target = 30;
        long startArr = System.nanoTime();
        int idxArr = arrOps.linearSearch(sampleArr, target);
        double timeSampleArr = (System.nanoTime() - startArr) / 1_000_000.0;

        long startList = System.nanoTime();
        int idxList = listOps.search(sampleList, target);
        double timeSampleList = (System.nanoTime() - startList) / 1_000_000.0;

        System.out.println("Pencarian " + target + " dalam Array: Ditemukan di indeks " + idxArr);
        System.out.println("Pencarian " + target + " dalam ArrayList: Ditemukan di indeks " + idxList);
        System.out.println();

        // Penyisipan (angka 25 di indeks 2)
        sampleArr = arrOps.insert(sampleArr, 2, 25);
        listOps.insert(sampleList, 2, 25);
        System.out.println("Array setelah penyisipan elemen 25: " + Arrays.toString(sampleArr));
        System.out.println("ArrayList setelah penyisipan elemen 25: " + sampleList);
        System.out.println();

        // Waktu Eksekusi Pencarian
        System.out.printf(Locale.US, "Waktu eksekusi pencarian pada Array: %.4f ms\n", timeSampleArr);
        System.out.printf(Locale.US, "Waktu eksekusi pencarian pada ArrayList: %.4f ms\n", timeSampleList);
        System.out.println("\n=================================================================");

        // =================================================================
        // BAGIAN 2: PENGUJIAN KINERJA (N = 10.000 ELEMEN)
        // =================================================================
        int N = 10000;
        System.out.println("=== PERBANDINGAN WAKTU EKSEKUSI (N = " + N + " ELEMEN) ===");

        int[] largeArr = new int[N];
        ArrayList<Integer> largeList = new ArrayList<>(N);
        for (int i = 0; i < N; i++) {
            largeArr[i] = i * 2;
            largeList.add(i * 2);
        }

        int searchTarget = (N - 1) * 2;
        int midIndex = N / 2;

        // 1. Waktu Pencarian Linear
        long start = System.nanoTime();
        arrOps.linearSearch(largeArr, searchTarget);
        double timeArrLinear = (System.nanoTime() - start) / 1_000_000.0;

        start = System.nanoTime();
        listOps.search(largeList, searchTarget);
        double timeListLinear = (System.nanoTime() - start) / 1_000_000.0;

        // 2. Waktu Pencarian Biner
        start = System.nanoTime();
        arrOps.binarySearch(largeArr, searchTarget);
        double timeArrBinary = (System.nanoTime() - start) / 1_000_000.0;

        start = System.nanoTime();
        Collections.binarySearch(largeList, searchTarget);
        double timeListBinary = (System.nanoTime() - start) / 1_000_000.0;

        // 3. Waktu Penyisipan di Tengah
        start = System.nanoTime();
        largeArr = arrOps.insert(largeArr, midIndex, 99999);
        double timeArrInsert = (System.nanoTime() - start) / 1_000_000.0;

        start = System.nanoTime();
        listOps.insert(largeList, midIndex, 99999);
        double timeListInsert = (System.nanoTime() - start) / 1_000_000.0;

        // 4. Waktu Penghapusan di Tengah
        start = System.nanoTime();
        largeArr = arrOps.delete(largeArr, midIndex);
        double timeArrDelete = (System.nanoTime() - start) / 1_000_000.0;

        start = System.nanoTime();
        listOps.delete(largeList, midIndex);
        double timeListDelete = (System.nanoTime() - start) / 1_000_000.0;

        // 5. Waktu Pengurutan (Data Acak)
        Random rand = new Random(42);
        int[] randomArr = new int[N];
        ArrayList<Integer> randomList = new ArrayList<>(N);
        for (int i = 0; i < N; i++) {
            int val = rand.nextInt(100000);
            randomArr[i] = val;
            randomList.add(val);
        }

        start = System.nanoTime();
        Arrays.sort(randomArr);
        double timeArrSort = (System.nanoTime() - start) / 1_000_000.0;

        start = System.nanoTime();
        listOps.sort(randomList);
        double timeListSort = (System.nanoTime() - start) / 1_000_000.0;

        // Cetak Tabel Perbandingan
        System.out.println("+-------------------------------+-----------------+-----------------+");
        System.out.printf("| %-29s | %-15s | %-15s |\n", "Operasi", "Array (ms)", "ArrayList (ms)");
        System.out.println("+-------------------------------+-----------------+-----------------+");
        System.out.printf(Locale.US, "| %-29s | %-15.5f | %-15.5f |\n", "Pencarian (Linear Search)", timeArrLinear, timeListLinear);
        System.out.printf(Locale.US, "| %-29s | %-15.5f | %-15.5f |\n", "Pencarian (Binary Search)", timeArrBinary, timeListBinary);
        System.out.printf(Locale.US, "| %-29s | %-15.5f | %-15.5f |\n", "Penyisipan (Indeks Tengah)", timeArrInsert, timeListInsert);
        System.out.printf(Locale.US, "| %-29s | %-15.5f | %-15.5f |\n", "Penghapusan (Indeks Tengah)", timeArrDelete, timeListDelete);
        System.out.printf(Locale.US, "| %-29s | %-15.5f | %-15.5f |\n", "Pengurutan (Sort)", timeArrSort, timeListSort);
        System.out.println("+-------------------------------+-----------------+-----------------+");
    }
}