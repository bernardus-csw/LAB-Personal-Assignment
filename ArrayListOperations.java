import java.util.ArrayList;
import java.util.Collections;

public class ArrayListOperations {

    // Traversal (Menampilkan isi ArrayList)
    public void traversal(ArrayList<Integer> list) {
        System.out.println("ArrayList Traversal: " + list.toString());
    }

    // 1a. Menambahkan elemen di akhir ArrayList
    public void add(ArrayList<Integer> list, int value) {
        list.add(value);
    }

    // 1b. Menyisipkan elemen pada indeks tertentu
    public void insert(ArrayList<Integer> list, int index, int value) {
        list.add(index, value);
    }

    // 2. Menghapus elemen pada indeks tertentu
    public void delete(ArrayList<Integer> list, int index) {
        list.remove(index);
    }

    // 3. Pencarian elemen dalam ArrayList
    public int search(ArrayList<Integer> list, int target) {
        return list.indexOf(target);
    }

    // 4. Mengurutkan elemen dalam ArrayList
    public void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }
}