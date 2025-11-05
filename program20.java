import java.util.*;

public class program20 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        System.out.println("Original List: " + numbers);

        numbers.clear();
        System.out.println("List after clear: " + numbers);
        System.out.println("Is list empty? " + numbers.isEmpty());
    }
}

