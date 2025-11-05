import java.util.*;

public class program14 {
    public static void main(String[] args) {
        List<String> original = new ArrayList<>(Arrays.asList("Red", "Green", "Blue"));
        List<String> immutable = Collections.unmodifiableList(original);

        System.out.println("Immutable List: " + immutable);

        // immutable.add("Yellow"); // Uncommenting this will throw UnsupportedOperationException
    }
}

