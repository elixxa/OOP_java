package praktika4.pr41;

import java.util.Scanner;

public class Task2 {

    public static void recursion(int n) {
        if (n == 1) {
            System.out.println(1);
            return;
        }

        recursion(n - 1);
        System.out.println(n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите n: ");
        int n = scanner.nextInt();

        recursion(n);
    }
}