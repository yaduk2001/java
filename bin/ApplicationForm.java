import java.applet.Applet;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class ApplicationForm extends Applet {

    private JTextField nameField;
    private JTextField emailField;
    private JTextField numField;
    private JTextField addressField;

    public void init() {

        setLayout(new GridLayout(5, 4));

        JLabel nameLabel = new JLabel("Name:");
        JLabel emailLabel = new JLabel("Email:");
        JLabel numLabel = new JLabel("Number:");
        JLabel addressLabel = new JLabel("Address:");

        // Increase the size of text fields by adjusting the column parameter
        nameField = new JTextField(30); // Increased size to fit 30 characters
        emailField = new JTextField(30); // Increased size to fit 30 characters
        numField = new JTextField(30); // Increased size to fit 30 characters
        addressField = new JTextField(30); // Increased size to fit 30 characters

        add(nameLabel);
        add(nameField);
        add(emailLabel);
        add(emailField);
        add(numLabel);
        add(numField);
        add(addressLabel);
        add(addressField);

        JButton submitButton = new JButton("Submit");

        add(submitButton);

        submitButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String email = emailField.getText();
                String number = numField.getText();
                String address = addressField.getText();

                // Process the form data here

                // Display a message to the user
                JOptionPane.showMessageDialog(ApplicationForm.this, "Form submitted!");
            }

        });
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Application Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        ApplicationForm applet = new ApplicationForm();
        frame.add(applet);
        frame.setVisible(true);

        applet.init();

        applet.start();

        frame.add(applet, BorderLayout.CENTER);

        frame.pack();

        frame.setVisible(true);

    }
}
