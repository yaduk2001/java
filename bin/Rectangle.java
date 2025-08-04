
import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class Rectangle extends Applet {
    public void paint(Graphics g) {

        setBackground(Color.yellow);
        g.setColor(Color.red);

        g.drawOvalc(50, 50, 200, 100);

        g.drawRect(100, 100, 300, 300);

    }
}