import java.util.*;

public class program4 {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(5, 10, 15, 20, 25));
        int threshold = 15;

        System.out.println("Original Set: " + set);
        set.headSet(threshold).clear(); // Removes elements less than threshold
        System.out.println("Modified Set (≥ " + threshold + "): " + set);
    }
}
