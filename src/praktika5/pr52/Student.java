package praktika5.pr52;

public class Student {
    private int iDNumber;
    private String name;
    private double gpa;

    public Student(int iDNumber, String name, double gpa) {
        this.iDNumber = iDNumber;
        this.name = name;
        this.gpa = gpa;
    }

    public int getIDNumber() {
        return iDNumber;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return iDNumber + " " + name + " GPA: " + gpa;
    }
}