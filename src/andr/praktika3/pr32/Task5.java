package andr.praktika3.pr32;

public class Task5 {
    public static void main(String[] args) {

        Circle[] circles = {
                new Circle(3),
                new Circle(7),
                new Circle(2),
                new Circle(10),
                new Circle(5)
        };

        Circle maxCircle = circles[0];

        for (Circle circle : circles) {
            if (circle.getArea() > maxCircle.getArea()) {
                maxCircle = circle;
            }
        }

        System.out.println("Самая большая площадь: " + maxCircle.getArea());
    }
}