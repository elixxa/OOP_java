package praktika6.pr61;

import java.util.LinkedList;

public class Task2 {

    public static void main(String[] args) {

        LinkedList<String> students = new LinkedList<>();

        students.add("Иван");
        students.add("Мария");

        students.addFirst("Анна");
        students.addLast("Алексей");

        System.out.println("Список:");
        System.out.println(students);

        System.out.println("Первый элемент: " + students.getFirst());
        System.out.println("Последний элемент: " + students.getLast());

        students.removeFirst();
        students.removeLast();

        System.out.println("\nПосле удаления первого и последнего:");
        System.out.println(students);

        System.out.println("Количество элементов: " + students.size());
    }
}