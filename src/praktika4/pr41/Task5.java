package praktika4.pr41;

import java.util.Scanner;

public class Task5 {

    public static int sumDigits(int n) {
        if (n < 10) {
            return n;
        }

        return n % 10 + sumDigits(n / 10);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите N: ");
        int n = scanner.nextInt();

        System.out.println("Сумма цифр: " + sumDigits(n));
    }
}