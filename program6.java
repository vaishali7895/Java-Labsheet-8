import java.util.*;

public class program6 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 9, 1, 7));
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("Sorted in descending order: " + numbers);
    }
}

