package andr.praktika3.pr31;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class RandomShapes extends JPanel {

    private Shape[] shapes = new Shape[20];
    private Random random = new Random();

    public RandomShapes() {

        for (int i = 0; i < shapes.length; i++) {

            Color color = new Color(
                    random.nextInt(256),
                    random.nextInt(256),
                    random.nextInt(256)
            );

            int x = random.nextInt(500);
            int y = random.nextInt(350);

            if (random.nextBoolean()) {
                shapes[i] = new Circle(color, x, y);
            } else {
                shapes[i] = new Rectangle(color, x, y);
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Random Shapes");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 450);

        RandomShapes panel = new RandomShapes();

        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }
}