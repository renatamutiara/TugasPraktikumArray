import java.util.ArrayList;

public class Comparison {

    public static void compareSearch(int[] arr, ArrayList<Integer> list, int key) {

        long start, end;

        // PENCARIAN
        start = System.nanoTime();
        ArrayOperations.linearSearch(arr, 30);
        end = System.nanoTime();
        long arraySearch = end - start;

        start = System.nanoTime();
        list.indexOf(30);
        end = System.nanoTime();
        long listSearch = end - start;

        // PENYISIPAN
        start = System.nanoTime();
        ArrayOperations.insert(arr, 25, 2);
        end = System.nanoTime();
        long arrayInsert = end - start;

        start = System.nanoTime();
        list.add(2, 25);
        end = System.nanoTime();
        long listInsert = end - start;

        // DELETE
        start = System.nanoTime();
        ArrayOperations.delete(arr, 2);
        end = System.nanoTime();
        long arrayDelete = end - start;

        start = System.nanoTime();
        list.remove(2);
        end = System.nanoTime();
        long listDelete = end - start;

        // OUTPUT TABEL
        System.out.println("\n=== TABEL PERBANDINGAN ===");
        System.out.println("Operasi\t\tArray (ns)\tArrayList (ns)");
        System.out.println("------------------------------------------");
        System.out.println("Search\t\t" + arraySearch + "\t\t" + listSearch);
        System.out.println("Insert\t\t" + arrayInsert + "\t\t" + listInsert);
        System.out.println("Delete\t\t" + arrayDelete + "\t\t" + listDelete);
    }
}