import javax.swing.*;
import java.awt.*;

public class SimplePaint extends JFrame {

    private DrawPanel drawPanel;
    private Color currentColor = Color.BLACK;

    public SimplePaint() {
        setTitle("Simple Java Paint - Modular");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Initialize the drawing canvas
        drawPanel = new DrawPanel();

        // Top Control Panel
        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(Color.LIGHT_GRAY);

        // Color Button
        JButton colorButton = new JButton("Choose Color");
        colorButton.setBackground(currentColor);
        colorButton.setForeground(Color.WHITE);
        colorButton.addActionListener(e -> {
            Color selected = JColorChooser.showDialog(this, "Select a Color", currentColor);
            if (selected != null) {
                currentColor = selected;
                colorButton.setBackground(currentColor);
                drawPanel.setCurrentColor(currentColor); // Update the panel's color
            }
        });
        controlPanel.add(colorButton);

        // Thickness btton
        controlPanel.add(new JLabel("Thickness:"));
        JSpinner thicknessSpinner = new JSpinner(new SpinnerNumberModel(2, 1, 50, 1));
        thicknessSpinner.addChangeListener(e -> {
            drawPanel.setCurrentThickness((int) thicknessSpinner.getValue());
        });
        controlPanel.add(thicknessSpinner);

        // Shape Selector
        String[] shapes = { "Line", "Rectangle", "Oval", "Triangle" };
        JComboBox<String> shapeSelector = new JComboBox<>(shapes);
        shapeSelector.addActionListener(e -> {
            drawPanel.setCurrentShapeType((String) shapeSelector.getSelectedItem());
        });
        controlPanel.add(shapeSelector);

        // Fill Checkbox
        JCheckBox fillCheckBox = new JCheckBox("Filled");
        fillCheckBox.addActionListener(e -> {
            drawPanel.setFilled(fillCheckBox.isSelected());
        });
        controlPanel.add(fillCheckBox);

        // Clear Button
        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> drawPanel.clearCanvas());
        controlPanel.add(clearButton);

        add(controlPanel, BorderLayout.NORTH);
        add(drawPanel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SimplePaint app = new SimplePaint();
            app.setLocationRelativeTo(null);
            app.setVisible(true);
        });
    }
}