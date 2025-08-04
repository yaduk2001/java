import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class CheckboxApplet extends Applet implements ItemListener {
    Checkbox cb1, cb2, cb3;
    Label label;

    public void init() {
        cb1 = new Checkbox("Option 1", false);
        cb2 = new Checkbox("Option 2", false);
        cb3 = new Checkbox("Option 3", false);

        cb1.addItemListener(this);
        cb2.addItemListener(this);
        cb3.addItemListener(this);

        label = new Label("Select options...");

        add(label);
        add(cb1);
        add(cb2);
        add(cb3);
        setBackground(Color.lightGray);
        setLayout(new FlowLayout());
    }

    public void itemStateChanged(ItemEvent e) {
        String msg = "";
        Checkbox source = (Checkbox) e.getItemSelectable();

        if (e.getStateChange() == ItemEvent.SELECTED) {
            msg = source.getLabel() + " is selected";
        } else {
            msg = source.getLabel() + " is deselected";
        }

        label.setText(msg);
    }

    public static void main(String[] args) {
        CheckboxApplet applet = new CheckboxApplet();
        Frame frame = new Frame("Checkbox Applet");
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });
        frame.add(applet);
        frame.setSize(300, 150);
        frame.setVisible(true);
    }
}
