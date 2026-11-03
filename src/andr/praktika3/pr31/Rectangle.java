package andr.praktika3.pr31;

import java.awt.*;

public class Rectangle extends Shape {

    public Rectangle(Color color, int x, int y) {
        super(color, x, y);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, 60, 40);
    }
}