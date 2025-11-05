import java.util.*;

public class program8 {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>(Arrays.asList(10, 25, 5, 40, 15));
        int max = Collections.max(set);
        int min = Collections.min(set);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }
}
