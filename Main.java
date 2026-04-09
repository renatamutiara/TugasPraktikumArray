import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        // Traversal
        ArrayOperations.traversal(arr);
        ArrayListOperations.traversal(list);

        // Pencarian
        int key = 30;

        int indexArr = ArrayOperations.linearSearch(arr, key);
        int indexList = ArrayListOperations.search(list, key);

        System.out.println("\nPencarian " + key + " dalam Array: indeks " + indexArr);
        System.out.println("Pencarian " + key + " dalam ArrayList: indeks " + indexList);

        // Penyisipan
        arr = ArrayOperations.insert(arr, 25, 2);
        list.add(2, 25);

        System.out.println("\nSetelah menyisipkan 25:");
        ArrayOperations.traversal(arr);
        ArrayListOperations.traversal(list);

        // Menghapus
        arr = ArrayOperations.delete(arr, 2);
        list.remove(2);

        System.out.println("\nSetelah menghapus index 2:");
        ArrayOperations.traversal(arr);
        ArrayListOperations.traversal(list);

        // Sort ArrayList
        ArrayListOperations.sort(list);
        System.out.println("\nArrayList setelah sorting:");
        ArrayListOperations.traversal(list);

        // Comparison
        Comparison.compareSearch(arr, list, key);
    }
}