import java.util.*;

public class program5 {
    public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));

        System.out.println("Original Set: " + set);
        System.out.println("pollFirst(): " + set.pollFirst());
        System.out.println("pollLast(): " + set.pollLast());
        System.out.println("Modified Set: " + set);
    }
}
