
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.swing.Color;


public class main {

    public static void main(String[] args) {
       
        JFrame frame = new JFrame("Click Me");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setColor(Color.RED);

       
        JButton clickMeButton = new JButton("Click Me");
        clickMeButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "You clicked the button!");

        });

        frame.getContentPane().add(clickMeButton);

        frame.setVisible(true);

    }
}