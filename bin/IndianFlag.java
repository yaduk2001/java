
import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class IndianFlag extends Applet {
    
    public void paint(Graphics g) {
        // Draw the saffron band
        g.setColor(Color.YELLOW);
        g.fillRect(0, 0, getWidth(), getHeight() / 2);
        
        // Draw the white band
        g.setColor(Color.WHITE);
        g.fillRect(0, getHeight() / 2, getWidth(), getHeight() / 2);
        
        // Draw the red band
        g.setColor(Color.RED);
        g.fillRect(0, 0, getWidth() / 8, getHeight());
        
        // Draw the Ashoka Chakra
        g.setColor(Color.YELLOW);
        g.fillOval(getWidth() / 2 - 100, getHeight() / 2 - 100, 200, 200);
        g.setColor(Color.BLACK);

        // Draw the 24 spokes
        for (int i = 0; i < 24; i++) {
            
            g.drawLine(getWidth() / 2, getHeight() / 2, getWidth() / 2 + (int) (100 * Math.cos(i * Math.PI / 12)), getHeight() / 2 + (int) (100 * Math.sin(i * Math.PI / 12)));
        }
        
        // Draw the center circle
        g.setColor(Color.YELLOW);
        g.fillOval(getWidth() / 2 - 10, getHeight() / 2 - 10, 20, 20);
        
        // Draw the center circle's black core
        g.setColor(Color.BLACK);
        g.fillOval(getWidth() / 2 - 10, getHeight() / 2 - 10, 10, 10);
        
        // Draw the white circle in the center
        g.setColor(Color.WHITE);
        g.fillOval(getWidth() / 2 - 5, getHeight() / 2 - 5, 10, 10);
        
        // Draw the five stars
        g.setColor(Color.WHITE);
        
        for (int i = 0; i < 5; i++) {
            
            int[] xPoints = {getWidth() / 2 - 25, getWidth() / 2 - 15, getWidth() / 2 - 5, getWidth() / 2 - 15, getWidth() / 2 - 25};
            int[] yPoints = {getHeight() / 2 - 10, getHeight() / 2 - 20, getHeight() / 2 - 30, getHeight() / 2 - 20, getHeight() / 2 - 10};
            
            g.fillPolygon(xPoints, yPoints, 5);
            
            int[] xPoints2 = {getWidth() / 2 + 5, getWidth() / 2 + 15, getWidth() / 2 + 25, getWidth() / 2 + 15, getWidth() / 2 + 5};

            g.fillPolygon(xPoints2, yPoints, 5);
            
            g.rotate(Math.PI / 12, getWidth() / 2, getHeight() / 2);
            
        }
        }
        
    }