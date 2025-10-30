// SECTION A,Question 1

import java.awt.*;
import java.awt.event.*;

public class MyShapes extends Frame {

    MyShapes() {
        setTitle("My shapes");
        setSize(400, 400);
        setBackground(Color.WHITE);
        setVisible(true);

        // Close the window when "X" is clicked
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void paint(Graphics g) {
        // Set color for outline
        g.setColor(new Color(184, 115, 51)); // Brownish-orange

        // Draw face circle
        g.drawOval(120, 100, 150, 150);

        // Draw eyes
        g.setColor(new Color(153, 76, 0)); // Darker brown
        g.fillOval(160, 150, 20, 20); // Left eye
        g.fillOval(210, 150, 20, 20); // Right eye

        // Draw smile
        g.setColor(new Color(184, 115, 51));
        g.drawArc(160, 180, 70, 40, 180, 180);
    }

    public static void main(String[] args) {
        new MyShapes();
    }
}