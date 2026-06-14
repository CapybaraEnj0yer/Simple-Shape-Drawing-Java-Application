import java.awt.*;

public abstract class Shape {
    protected int x1, y1, x2, y2;
    protected Color color;
    protected int thickness;
    protected boolean filled;

    public Shape(int x1, int y1, Color color, int thickness, boolean filled) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x1;
        this.y2 = y1;
        this.color = color;
        this.thickness = thickness;
        this.filled = filled;
    }

    public void setX2(int x2) {
        this.x2 = x2;
    }

    public void setY2(int y2) {
        this.y2 = y2;
    }

    // methods for calculating bounding boxes
    protected int getMinX() {
        return Math.min(x1, x2);
    }

    protected int getMinY() {
        return Math.min(y1, y2);
    }

    protected int getWidth() {
        return Math.abs(x1 - x2);
    }

    protected int getHeight() {
        return Math.abs(y1 - y2);
    }

    // Setup the graphics context before drawing
    protected void applyStyle(Graphics2D g2) {
        g2.setColor(color);
        g2.setStroke(new BasicStroke(thickness));
    }

    public abstract void draw(Graphics2D g2);
}