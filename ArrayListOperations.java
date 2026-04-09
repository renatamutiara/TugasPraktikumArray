import java.util.ArrayList;
import java.util.Collections;

public class ArrayListOperations {

    // Tambah elemen
    public static void add(ArrayList<Integer> list, int value) {
        list.add(value);
    }

    // Hapus elemen
    public static void remove(ArrayList<Integer> list, int value) {
        list.remove(Integer.valueOf(value));
    }

    // Search
    public static int search(ArrayList<Integer> list, int key) {
        return list.indexOf(key);
    }

    // Sort
    public static void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }

    // Traversal
    public static void traversal(ArrayList<Integer> list) {
        System.out.println("ArrayList Traversal: " + list);
    }
}