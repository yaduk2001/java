
import javax.swing.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
public class Main {

    public static void main(String[] args) {
        // Create a frame
        JFrame frame = new JFrame("Click Me");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        // Create a button and add it to the frame
        JButton clickMeButton = new JButton("Click Me");
        clickMeButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "You clicked the button!");

        });

        frame.getContentPane().add(clickMeButton);

        // Make the frame visible
        frame.setVisible(true);

    }
}