import java.util.*;

public class program12 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("apple", "banana", "apple", "cherry"));
        Collections.replaceAll(list, "apple", "orange");
        System.out.println("Modified List: " + list);
    }
}

