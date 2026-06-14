import java.awt.Graphics2D;
import java.awt.Color;

public class TriangleShape extends Shape {

    public TriangleShape(int x1, int y1, Color color, int thickness, boolean filled) {
        super(x1, y1, color, thickness, filled);
    }

    @Override
    public void draw(Graphics2D g2) {
        applyStyle(g2);

        // The apex of the triangle is at the center X, but stays at the starting Y
        int apexX = (x1 + x2) / 2;
        int apexY = y1;

        // The base of the triangle is drawn at the ending Y
        int baseY = y2;

        // The width of the base is determined by the left and right X bounds
        int leftX = Math.min(x1, x2);
        int rightX = Math.max(x1, x2);

        int[] xPoints = { apexX, leftX, rightX };
        int[] yPoints = { apexY, baseY, baseY };

        if (filled) {
            g2.fillPolygon(xPoints, yPoints, 3);
        } else {
            g2.drawPolygon(xPoints, yPoints, 3);
        }
    }
}