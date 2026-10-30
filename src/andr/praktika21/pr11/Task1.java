package andr.praktika21.pr11;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class Task1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите год получения задания: ");
        int year = scanner.nextInt();

        System.out.print("Введите месяц получения задания: ");
        int month = scanner.nextInt();

        System.out.print("Введите день получения задания: ");
        int day = scanner.nextInt();

        System.out.print("Введите час получения задания: ");
        int hour = scanner.nextInt();

        System.out.print("Введите минуты получения задания: ");
        int minute = scanner.nextInt();

        Calendar received = Calendar.getInstance();

        received.set(Calendar.YEAR, year);
        received.set(Calendar.MONTH, month - 1);
        received.set(Calendar.DAY_OF_MONTH, day);
        received.set(Calendar.HOUR_OF_DAY, hour);
        received.set(Calendar.MINUTE, minute);
        received.set(Calendar.SECOND, 0);

        Date receivedDate = received.getTime();

        Date submitDate = new Date();

        SimpleDateFormat format =
                new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");

        System.out.println();
        System.out.println("Разработчик: Андрюшенкова");
        System.out.println("Дата получения задания: "
                + format.format(receivedDate));
        System.out.println("Дата сдачи задания: "
                + format.format(submitDate));
    }
}