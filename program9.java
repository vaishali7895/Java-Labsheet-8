import java.util.*;

public class program9 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "apple", "cherry", "apple");
        int count = Collections.frequency(list, "apple");
        System.out.println("Frequency of 'apple': " + count);
    }
}

