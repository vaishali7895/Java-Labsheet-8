import java.util.*;

public class program10 {
    public static void main(String[] args) {
        List<String> unsafeList = new ArrayList<>();
        List<String> safeList = Collections.synchronizedList(unsafeList);

        safeList.add("One");
        safeList.add("Two");

        synchronized (safeList) {
            for (String item : safeList) {
                System.out.println(item);
            }
        }
    }
}

