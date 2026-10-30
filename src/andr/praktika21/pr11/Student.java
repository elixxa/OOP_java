package andr.praktika21.pr11;

import java.text.DateFormat;
import java.util.Date;

public class Student {

    private String fullName;
    private Date birthDate;

    public Student(String fullName, Date birthDate) {
        this.fullName = fullName;
        this.birthDate = birthDate;
    }

    public String getBirthDate(String format) {

        DateFormat dateFormat;

        switch (format.toLowerCase()) {

            case "short":
                dateFormat =
                        DateFormat.getDateInstance(DateFormat.SHORT);
                break;

            case "medium":
                dateFormat =
                        DateFormat.getDateInstance(DateFormat.MEDIUM);
                break;

            case "full":
                dateFormat =
                        DateFormat.getDateInstance(DateFormat.FULL);
                break;

            default:
                dateFormat =
                        DateFormat.getDateInstance();
        }

        return dateFormat.format(birthDate);
    }

    @Override
    public String toString() {
        return "Студент: " + fullName
                + ", дата рождения: "
                + getBirthDate("medium");
    }
}