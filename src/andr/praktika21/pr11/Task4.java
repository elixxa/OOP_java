package andr.praktika21.pr11;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите год: ");
        int year = scanner.nextInt();

        System.out.print("Введите месяц: ");
        int month = scanner.nextInt();

        System.out.print("Введите число: ");
        int day = scanner.nextInt();

        System.out.print("Введите часы: ");
        int hour = scanner.nextInt();

        System.out.print("Введите минуты: ");
        int minute = scanner.nextInt();

        Calendar calendar = Calendar.getInstance();

        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month - 1);
        calendar.set(Calendar.DAY_OF_MONTH, day);
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, 0);

        Date date = calendar.getTime();

        SimpleDateFormat format =
                new SimpleDateFormat("dd.MM.yyyy HH:mm");

        System.out.println();
        System.out.println("Объект Calendar: "
                + format.format(calendar.getTime()));

        System.out.println("Объект Date: "
                + format.format(date));
    }
}