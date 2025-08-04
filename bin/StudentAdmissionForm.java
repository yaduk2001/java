
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class StudentAdmissionForm extends JFrame {

    private JTextField nameField, rollNoField, ageField;
    private JComboBox<String> genderCombo;
    private JButton submitButton;

    public StudentAdmissionForm() {
        setTitle("Student Admission Form");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(0, 2));
        
        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField(20);
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        
        JLabel rollNoLabel = new JLabel("Roll No:");
        rollNoField = new JTextField(20);
        formPanel.add(rollNoLabel);
        formPanel.add(rollNoField);
        
        JLabel genderLabel = new JLabel("Gender:");
        String[] genders = {"Male", "Female", "Other"};
        genderCombo = new JComboBox<>(genders);
        formPanel.add(genderLabel);
        formPanel.add(genderCombo);
        
        JLabel ageLabel = new JLabel("Age:");
        ageField = new JTextField(20);
        formPanel.add(ageLabel);
        formPanel.add(ageField);
        
        submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String rollNo = rollNoField.getText();
                String gender = (String) genderCombo.getSelectedItem();
                int age = Integer.parseInt(ageField.getText());
                
                // Process the student details here
                System.out.println("Name: " + name);
                System.out.println("Roll No: " + rollNo);

        });
        
        formPanel.add(new JLabel(""));
        formPanel.add(submitButton);
        
       formPanel.add(formPanel);
}

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {
                new StudentAdmissionForm().setVisible(true);
            }
        });
    }
}
