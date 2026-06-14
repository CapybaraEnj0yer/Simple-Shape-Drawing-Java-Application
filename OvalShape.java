import java.awt.Graphics2D;
import java.awt.Color;

public class OvalShape extends Shape {
    public OvalShape(int x1, int y1, Color color, int thickness, boolean filled) {
        super(x1, y1, color, thickness, filled);
    }

    @Override
    public void draw(Graphics2D g2) {
        applyStyle(g2);
        if (filled)
            g2.fillOval(getMinX(), getMinY(), getWidth(), getHeight());
        else
            g2.drawOval(getMinX(), getMinY(), getWidth(), getHeight());
    }
}