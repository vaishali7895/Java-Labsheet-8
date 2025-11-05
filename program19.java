import java.util.*;

public class program19 {
    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>(Arrays.asList("A", "B", "C"));
        List<String> list2 = new ArrayList<>(Arrays.asList("D", "E"));

        list1.addAll(list2);
        System.out.println("Merged List: " + list1);
    }
}

