
import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JApplet;

public class rec extends JApplet {
    public void init() {
        setBackground(Color.white);
        setForeground(Color.black);
    }

    public void paint(Graphics g) {
        g.setColor(Color.black);
        g.drawRect(50, 50, 200, 150); // Draw rectangle
        g.setColor(Color.red);
        g.drawOval(75, 75, 150, 100); // Draw circle inside rectangl
    }
}