package praktika4.pr41;

import java.util.Scanner;

public class Task3 {

    public static void recursion(int a, int b) {

        System.out.println(a);

        if (a == b) {
            return;
        }

        if (a < b) {
            recursion(a + 1, b);
        } else {
            recursion(a - 1, b);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите A: ");
        int a = scanner.nextInt();

        System.out.print("Введите B: ");
        int b = scanner.nextInt();

        recursion(a, b);
    }
}