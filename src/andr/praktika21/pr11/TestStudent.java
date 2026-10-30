package andr.praktika21.pr11;

import java.util.Calendar;

public class TestStudent {

    public static void main(String[] args) {

        Calendar birth = Calendar.getInstance();

        birth.set(Calendar.YEAR, 2005);
        birth.set(Calendar.MONTH, Calendar.MAY);
        birth.set(Calendar.DAY_OF_MONTH, 15);

        Student student =
                new Student("Иванов Иван", birth.getTime());

        System.out.println(student);

        System.out.println("Короткий формат: "
                + student.getBirthDate("short"));

        System.out.println("Средний формат: "
                + student.getBirthDate("medium"));

        System.out.println("Полный формат: "
                + student.getBirthDate("full"));
    }
}