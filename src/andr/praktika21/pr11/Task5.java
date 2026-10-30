package andr.praktika21.pr11;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Task5 {

    private static final int SIZE = 100000;
    private static final int OPERATIONS = 1000;

    public static void main(String[] args) {

        System.out.println("Добавление в конец:");

        long arrayAdd = testAdd(new ArrayList<>());
        long linkedAdd = testAdd(new LinkedList<>());

        printResult(arrayAdd, linkedAdd);


        System.out.println("\nВставка в начало:");

        ArrayList<Integer> arrayList1 = new ArrayList<>();
        LinkedList<Integer> linkedList1 = new LinkedList<>();

        fillList(arrayList1);
        fillList(linkedList1);

        long arrayInsert = testInsert(arrayList1);
        long linkedInsert = testInsert(linkedList1);

        printResult(arrayInsert, linkedInsert);


        System.out.println("\nУдаление из начала:");

        ArrayList<Integer> arrayList2 = new ArrayList<>();
        LinkedList<Integer> linkedList2 = new LinkedList<>();

        fillList(arrayList2);
        fillList(linkedList2);

        long arrayRemove = testRemove(arrayList2);
        long linkedRemove = testRemove(linkedList2);

        printResult(arrayRemove, linkedRemove);


        System.out.println("\nПоиск элемента:");

        ArrayList<Integer> arrayList3 = new ArrayList<>();
        LinkedList<Integer> linkedList3 = new LinkedList<>();

        fillList(arrayList3);
        fillList(linkedList3);

        long arraySearch = testSearch(arrayList3);
        long linkedSearch = testSearch(linkedList3);

        printResult(arraySearch, linkedSearch);
    }


    private static void fillList(List<Integer> list) {

        for (int i = 0; i < SIZE; i++) {
            list.add(i);
        }
    }


    private static long testAdd(List<Integer> list) {

        long startTime = System.nanoTime();

        for (int i = 0; i < SIZE; i++) {
            list.add(i);
        }

        return System.nanoTime() - startTime;
    }


    private static long testInsert(List<Integer> list) {

        long startTime = System.nanoTime();

        for (int i = 0; i < OPERATIONS; i++) {
            list.add(0, i);
        }

        return System.nanoTime() - startTime;
    }


    private static long testRemove(List<Integer> list) {

        long startTime = System.nanoTime();

        for (int i = 0; i < OPERATIONS; i++) {
            list.remove(0);
        }

        return System.nanoTime() - startTime;
    }


    private static long testSearch(List<Integer> list) {

        long startTime = System.nanoTime();

        for (int i = 0; i < 100; i++) {
            list.contains(SIZE - 1);
        }

        return System.nanoTime() - startTime;
    }


    private static void printResult(long arrayTime,
                                    long linkedTime) {

        System.out.println(
                "ArrayList: "
                        + arrayTime / 1_000_000.0
                        + " мс");

        System.out.println(
                "LinkedList: "
                        + linkedTime / 1_000_000.0
                        + " мс");
    }
}