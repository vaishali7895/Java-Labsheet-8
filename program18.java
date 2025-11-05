import java.util.*;

class Student implements Comparable<Student> {
    String name;
    int score;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public int compareTo(Student other) {
        return Integer.compare(this.score, other.score); // Sort by score
    }

    public String toString() {
        return name + " (Score: " + score + ")";
    }
}

public class program18 {
    public static void main(String[] args) {
        TreeSet<Student> students = new TreeSet<>();
        students.add(new Student("Alice", 85));
        students.add(new Student("Bob", 92));
        students.add(new Student("Charlie", 78));

        for (Student s : students) {
            System.out.println(s);
        }
    }
}
