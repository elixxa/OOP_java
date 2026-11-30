package praktika5.pr52;

public class Task1 {

    public static void main(String[] args) {

        Student[] students = {
                new Student(101, "Анна", 4.2),
                new Student(102, "Иван", 3.5),
                new Student(103, "Мария", 4.8),
                new Student(104, "Алексей", 3.9)
        };

        SortingStudentsByGPA sorter = new SortingStudentsByGPA();

        sorter.quickSort(students, 0, students.length - 1);

        for (Student student : students) {
            System.out.println(student);
        }
    }
}