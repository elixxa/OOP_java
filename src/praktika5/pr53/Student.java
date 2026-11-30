package praktika5.pr53;

public class Student {

    private int idNumber;
    private String name;

    public Student(int idNumber, String name) {
        this.idNumber = idNumber;
        this.name = name;
    }

    public int getIdNumber() {
        return idNumber;
    }

    @Override
    public String toString() {
        return idNumber + " " + name;
    }
}