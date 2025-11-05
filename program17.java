import java.util.*;

public class program17 {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        List<String> list = new ArrayList<>(set);
        System.out.println("Converted ArrayList: " + list);
    }
}

