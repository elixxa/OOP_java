package praktika5.pr54;

import java.util.Arrays;

public class Task3 {

    public static void main(String[] args) {

        Student[] students = {
                new Student(105, "Анна"),
                new Student(102, "Иван"),
                new Student(108, "Мария"),
                new Student(101, "Алексей")
        };

        Arrays.sort(students);

        for (Student student : students) {
            System.out.println(student);
        }
    }
}