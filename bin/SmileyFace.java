import java.applet.Applet;
import java.awt.Button;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SmileyFace extends Applet implements ActionListener {
    Button happyButton, sadButton;
    Image happyImage, sadImage;
    Label label;
    boolean isHappy = true;

    public void init() {
        happyButton = new Button("Happy");
        sadButton = new Button("Sad");
        label = new Label();

        happyButton.addActionListener(this);
        sadButton.addActionListener(this);

        add(happyButton);
        add(sadButton);
        add(label);

        // Load the images
        happyImage = getImage(getDocumentBase(), "happ.gif");
        sadImage = getImage(getDocumentBase(), "sad.gif");

        setBackground(Color.white);
        setForeground(Color.black);
    }

    public void paint(Graphics g) {
        // Draw the initial face
        g.drawString("Click a button to see a face", 50, 50);
        if (isHappy) {
            // Draw happy face
            g.drawImage(happyImage, 100, 100, this);
        } else {
            // Draw sad face
            g.drawImage(sadImage, 100, 100, this);
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == happyButton) {
            label.setText("You clicked Happy!");
            isHappy = true;
        } else if (e.getSource() == sadButton) {
            label.setText("You clicked Sad!");
            isHappy = false;
        }
        repaint();
    }
}
