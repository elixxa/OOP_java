package praktika4.pr41;

import java.util.Scanner;

public class Task4 {

    public static int countNumbers(int position, int k, int sum) {

        if (position == k) {
            if (sum == 0) {
                return 1;
            }
            return 0;
        }

        int count = 0;

        int startDigit;

        if (position == 0) {
            startDigit = 1;
        } else {
            startDigit = 0;
        }

        for (int digit = startDigit; digit <= 9; digit++) {

            if (digit <= sum) {
                count += countNumbers(
                        position + 1,
                        k,
                        sum - digit
                );
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите k: ");
        int k = scanner.nextInt();

        System.out.print("Введите s: ");
        int s = scanner.nextInt();

        int result = countNumbers(0, k, s);

        System.out.println("Количество чисел: " + result);
    }
}