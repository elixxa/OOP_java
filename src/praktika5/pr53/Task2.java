package praktika5.pr53;

public class Task2 {

    public static void mergeSort(Student[] students) {
        if (students.length < 2) {
            return;
        }

        int middle = students.length / 2;

        Student[] left = new Student[middle];
        Student[] right = new Student[students.length - middle];

        for (int i = 0; i < middle; i++) {
            left[i] = students[i];
        }

        for (int i = middle; i < students.length; i++) {
            right[i - middle] = students[i];
        }

        mergeSort(left);
        mergeSort(right);

        merge(students, left, right);
    }

    public static void merge(Student[] students, Student[] left, Student[] right) {

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {

            if (left[i].getIdNumber() < right[j].getIdNumber()) {
                students[k] = left[i];
                i++;
            } else {
                students[k] = right[j];
                j++;
            }

            k++;
        }

        while (i < left.length) {
            students[k] = left[i];
            i++;
            k++;
        }

        while (j < right.length) {
            students[k] = right[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {

        Student[] list1 = {
                new Student(105, "Анна"),
                new Student(101, "Иван")
        };

        Student[] list2 = {
                new Student(104, "Мария"),
                new Student(102, "Алексей"),
                new Student(103, "Ольга")
        };

        Student[] allStudents =
                new Student[list1.length + list2.length];

        int index = 0;

        for (Student student : list1) {
            allStudents[index] = student;
            index++;
        }

        for (Student student : list2) {
            allStudents[index] = student;
            index++;
        }

        mergeSort(allStudents);

        System.out.println("Объединенный отсортированный список:");

        for (Student student : allStudents) {
            System.out.println(student);
        }
    }
}