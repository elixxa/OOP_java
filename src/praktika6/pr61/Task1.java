package praktika6.pr61;

import java.util.ArrayList;

public class Task1 {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Анна");
        students.add("Иван");
        students.add("Мария");

        System.out.println("Исходный список:");
        System.out.println(students);

        students.add("Алексей");

        System.out.println("\nПосле добавления:");
        System.out.println(students);

        students.remove("Иван");

        System.out.println("\nПосле удаления:");
        System.out.println(students);

        System.out.println("\nКоличество элементов: " + students.size());

        System.out.println("Первый элемент: " + students.get(0));

        System.out.println("Есть ли Мария: " + students.contains("Мария"));
    }
}