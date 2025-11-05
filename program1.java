import java.util.*;

public class program1 {
    public static void main(String[] args) {
        SortedSet<String> set = new TreeSet<>(Arrays.asList("Apple", "Banana", "Cherry", "Date", "Fig", "Grape"));

        System.out.println("Original Set: " + set);
        System.out.println("HeadSet (before 'Date'): " + set.headSet("Date"));
        System.out.println("TailSet (from 'Date'): " + set.tailSet("Date"));
        System.out.println("SubSet ('Banana' to 'Fig'): " + set.subSet("Banana", "Fig"));
    }
}

