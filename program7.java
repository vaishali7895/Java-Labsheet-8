import java.util.*;

public class program7 {
    public static void main(String[] args) {
        LinkedList<String> items = new LinkedList<>(Arrays.asList("A", "B", "C", "D", "E"));
        Collections.shuffle(items);
        System.out.println("Shuffled LinkedList: " + items);
    }
}
