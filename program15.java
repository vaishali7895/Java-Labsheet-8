import java.util.*;

public class program15 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "apple", "cherry", "banana");
        Set<String> uniqueSet = new HashSet<>(list);
        System.out.println("Unique elements: " + uniqueSet);
    }
}

