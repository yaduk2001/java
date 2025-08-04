import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class IF extends Applet {

    public void paint(Graphics g) {
        // Set the background color to white
        g.setColor(Color.white);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Draw the saffron band
        g.setColor(Color.orange);
        g.fillRect(0, 0, getWidth(), getHeight() / 3);

        // Draw the white band
        g.setColor(Color.white);
        g.fillRect(0, getHeight() / 3, getWidth(), getHeight() / 3);

        // Draw the green band
        g.setColor(Color.green);
        g.fillRect(0, 2 * getHeight() / 3, getWidth(), getHeight() / 3);

        // Draw the Ashoka Chakra
        g.setColor(Color.blue);
        g.drawOval(getWidth() / 2 - 50, getHeight() / 2 - 50, 100, 100);

        // Draw the spokes of the Ashoka Chakra
        for (int i = 0; i < 24; i++) {
            double angle = Math.PI * i / 12; // Convert degrees to radians
            int x = (int) (getWidth() / 2 + 50 * Math.cos(angle));
            int y = (int) (getHeight() / 2 + 50 * Math.sin(angle));
            g.drawLine(getWidth() / 2, getHeight() / 2, x, y);
        }
    }
}
