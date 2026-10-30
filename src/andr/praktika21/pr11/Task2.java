package andr.praktika21.pr11;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите год: ");
        int year = scanner.nextInt();

        System.out.print("Введите месяц: ");
        int month = scanner.nextInt();

        System.out.print("Введите день: ");
        int day = scanner.nextInt();

        System.out.print("Введите час: ");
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

        Date userDate = calendar.getTime();
        Date currentDate = new Date();

        SimpleDateFormat format =
                new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");

        System.out.println("Введённая дата: "
                + format.format(userDate));

        System.out.println("Текущая дата: "
                + format.format(currentDate));

        if (userDate.before(currentDate)) {
            System.out.println("Введённая дата раньше текущей.");
        }
        else if (userDate.after(currentDate)) {
            System.out.println("Введённая дата позже текущей.");
        }
        else {
            System.out.println("Даты равны.");
        }
    }
}