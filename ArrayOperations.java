import java.util.Arrays;

public class ArrayOperations {

    // 1. Traversal (Menampilkan isi array)
    public void traversal(int[] arr) {
        System.out.println("Array Traversal: " + Arrays.toString(arr));
    }

    // 2a. Pencarian Linear (Linear Search)
    public int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // 2b. Pencarian Biner (Binary Search - array harus terurut)
    public int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    // 3. Penyisipan nilai pada indeks tertentu menggunakan System.arraycopy
    public int[] insert(int[] arr, int index, int value) {
        if (index < 0 || index > arr.length) {
            throw new IndexOutOfBoundsException("Indeks di luar batas: " + index);
        }
        int[] newArr = new int[arr.length + 1];

        // Salin elemen sebelum indeks sisipan
        System.arraycopy(arr, 0, newArr, 0, index);
        // Sisipkan elemen baru
        newArr[index] = value;
        // Salin sisa elemen setelah indeks sisipan
        System.arraycopy(arr, index, newArr, index + 1, arr.length - index);

        return newArr;
    }

    // 4. Penghapusan nilai pada indeks tertentu menggunakan System.arraycopy
    public int[] delete(int[] arr, int index) {
        if (index < 0 || index >= arr.length) {
            throw new IndexOutOfBoundsException("Indeks di luar batas: " + index);
        }
        int[] newArr = new int[arr.length - 1];

        // Salin elemen sebelum indeks yang dihapus
        System.arraycopy(arr, 0, newArr, 0, index);
        // Salin sisa elemen setelah indeks yang dihapus
        System.arraycopy(arr, index + 1, newArr, index, arr.length - index - 1);

        return newArr;
    }
}