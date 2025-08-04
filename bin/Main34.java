
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class CheckBoxForm extends JFrame {
    private JCheckBox checkBox1;
    private JCheckBox checkBox2;
    private JComboBox<String> dropdownList;

    public CheckBoxForm() {
        setTitle("CheckBox Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null);

        checkBox1 = new JCheckBox("Option 1");
        checkBox2 = new JCheckBox("Option 2");
        dropdownList = new JComboBox<>(new String[] { "Item 1", "Item 2", "Item 3" });

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(checkBox1);
        panel.add(checkBox2);
        panel.add(dropdownList);

        add(panel);

        checkBox1.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                if (checkBox1.isSelected()) {
                    System.out.println("Option 1 selected");
                } else {
                    System.out.println("Option 1 deselected");
                }
            }

        });
    }

    class Main34 {
        public static void main(String[] args) {
            SwingUtilities.invokeLater(new Runnable() {

                @Override
                public void run() {
                    CheckBoxForm form = new CheckBoxForm();
                    form.setVisible(true);
                }

            });
        }
    }
}