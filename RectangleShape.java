import java.awt.Graphics2D;
import java.awt.Color;

public class RectangleShape extends Shape {
    public RectangleShape(int x1, int y1, Color color, int thickness, boolean filled) {
        super(x1, y1, color, thickness, filled);
    }

    @Override
    public void draw(Graphics2D g2) {
        applyStyle(g2);
        if (filled)
            g2.fillRect(getMinX(), getMinY(), getWidth(), getHeight());
        else
            g2.drawRect(getMinX(), getMinY(), getWidth(), getHeight());
    }
}