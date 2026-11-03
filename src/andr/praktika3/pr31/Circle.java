package andr.praktika3.pr31;

import java.awt.*;

public class Circle extends Shape {

    public Circle(Color color, int x, int y) {
        super(color, x, y);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, 50, 50);
    }
}