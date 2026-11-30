package praktika6.pr61;

public class Task3 {

    public static void main(String[] args) {

        MyArrayList list = new MyArrayList();

        list.add("Анна");
        list.add("Иван");
        list.add("Мария");
        list.add("Алексей");

        System.out.println("Исходная коллекция:");
        list.print();

        System.out.println("\nЭлемент с индексом 1:");
        System.out.println(list.get(1));

        list.remove(1);

        System.out.println("\nПосле удаления:");
        list.print();

        System.out.println("\nРазмер: " + list.size());
    }
}