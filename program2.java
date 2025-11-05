import java.util.*;

public class program2 {
    public static void main(String[] args) {
        NavigableSet<Integer> set = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));

        int key = 35;
        System.out.println("Set: " + set);
        System.out.println("Floor of " + key + ": " + set.floor(key));     // ≤ key
        System.out.println("Ceiling of " + key + ": " + set.ceiling(key)); // ≥ key
        System.out.println("Lower than " + key + ": " + set.lower(key));   // < key
        System.out.println("Higher than " + key + ": " + set.higher(key)); // > key
    }
}
