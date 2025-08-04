
import java.applet.Applet;
import java.awt.Graphics;

public class Circle extends Applet {
    public void paint(Graphics g) {
        int centerX = 150;
        int centerY = 150;
        int radius = 100;

        g.drawOval(centerX - radius, centerY - radius, radius * 2, radius * 2);

    }

}