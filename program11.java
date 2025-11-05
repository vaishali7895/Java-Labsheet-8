import java.util.*;

public class program11 {
    public static void main(String[] args) {
        List<String> source = Arrays.asList("A", "B", "C", "D");
        List<String> destination = new ArrayList<>(Arrays.asList("", "", "", ""));

        Collections.copy(destination, source);
        System.out.println("Copied List: " + destination);
    }
}

