import java.awt.Graphics2D;
import java.awt.Color;

public class LineShape extends Shape {
    public LineShape(int x1, int y1, Color color, int thickness, boolean filled) {
        super(x1, y1, color, thickness, filled);
    }

    @Override
    public void draw(Graphics2D g2) {
        applyStyle(g2);
        g2.drawLine(x1, y1, x2, y2);
    }
}