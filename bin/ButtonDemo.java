
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class ButtonDemo extends JFrame {
    private JButton yesButton;
    private JButton noButton;
    private JButton maybeButton;
    private JTextArea textArea;

    public void ButtonDemo() {
        setTitle("Button Demo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);

        yesButton = new JButton("Yes");
        noButton = new JButton("No");
        maybeButton = new JButton("Maybe");
        textArea = new JTextArea(10, 30);

        yesButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.setText("You clicked Yes button");
            }

        });
        noButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.setText("You clicked No button");
            }
        });
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {
                ButtonDemo demo = new ButtonDemo();
                demo.setVisible(true);
            }
        });

    }
}