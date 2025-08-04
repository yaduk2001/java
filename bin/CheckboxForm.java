
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class StudentAdmissionForm extends JFrame {

    private JComboBox<String> classCombo;
    private JCheckBox[] hobbyCheckboxes;

    public StudentAdmissionForm() {
        setTitle("Student Admission Form");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create class combo box
        String[] classes = { "Class 1", "Class 2", "Class 3" };
        classCombo = new JComboBox<>(classes);

        // Create hobby checkboxes
        String[] hobbies = { "Reading", "Swimming", "Playing Chess" };
        hobbyCheckboxes = new JCheckBox[hobbies.length];
        for (int i = 0; i < hobbyCheckboxes.length; i++) {

            hobbyCheckboxes[i] = new JCheckBox(hobbies[i]);
        }

        // Add components to the form
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1));
        panel.add(new JLabel("Class:"));
        panel.add(classCombo);
        panel.add(new JLabel("Hobbies:"));
        for (JCheckBox checkbox : hobbyCheckboxes) {

            panel.add(checkbox);
        }

    }

}

public static void main(String[] args) {
    StudentAdmissionForm form = new StudentAdmissionForm();
    form.setVisible(true);

    // Example of accessing selected class and hobbies
    String selectedClass = (String) form.classCombo.getSelectedItem();
    String[] selectedHobbies = new String[form.hobbyCheckboxes.length];
    int count = 0;

    for (int i = 0; i < form.hobbyCheckboxes.length; i++) {

        if (form.hobbyCheckboxes[i].isSelected()) {
            selectedHobbies[count++] = form.hobbyCheckboxes[i].getText();
        }

    }
}
