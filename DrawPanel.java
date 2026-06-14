import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class DrawPanel extends JPanel {
    private ArrayList<Shape> savedShapes = new ArrayList<>();
    private Shape currentShape = null;

    private Color currentColor = Color.BLACK;
    private String currentShapeType = "Line";
    private int currentThickness = 2;
    private boolean isFilled = false;

    public DrawPanel() {
        setBackground(Color.WHITE);
        MouseHandler handler = new MouseHandler();
        addMouseListener(handler);
        addMouseMotionListener(handler);
    }

    public void setCurrentColor(Color color) {
        this.currentColor = color;
    }

    public void setCurrentShapeType(String type) {
        this.currentShapeType = type;
    }

    public void setCurrentThickness(int thickness) {
        this.currentThickness = thickness;
    }

    public void setFilled(boolean filled) {
        this.isFilled = filled;
    }

    public void clearCanvas() {
        savedShapes.clear();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Shape shape : savedShapes) {
            shape.draw(g2);
        }

        if (currentShape != null) {
            currentShape.draw(g2);
        }
    }

    private Shape createShape(int x, int y) {
        switch (currentShapeType) {
            case "Line":
                return new LineShape(x, y, currentColor, currentThickness, isFilled);
            case "Rectangle":
                return new RectangleShape(x, y, currentColor, currentThickness, isFilled);
            case "Oval":
                return new OvalShape(x, y, currentColor, currentThickness, isFilled);
            case "Triangle":
                return new TriangleShape(x, y, currentColor, currentThickness, isFilled);
            default:
                return new LineShape(x, y, currentColor, currentThickness, isFilled);
        }
    }

    private class MouseHandler extends MouseAdapter {
        @Override
        public void mousePressed(MouseEvent e) {
            currentShape = createShape(e.getX(), e.getY());
        }

        @Override
        public void mouseDragged(MouseEvent e) {
            if (currentShape != null) {
                currentShape.setX2(e.getX());
                currentShape.setY2(e.getY());
                repaint();
            }
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            if (currentShape != null) {
                currentShape.setX2(e.getX());
                currentShape.setY2(e.getY());
                savedShapes.add(currentShape);
                currentShape = null;
                repaint();
            }
        }
    }
}