
import java.applet.Applet;
import java.awt.FlowLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class DropDownMenu extends Applet {
    private JComboBox<String> osComboBox;
    private JComboBox<String> browserComboBox;
  
    @Override  
    public void init() {
        String[] osOptions = {"Windows", "MacOS", "Linux"};
        String[] browserOptions = {"Chrome", "Firefox", "Safari", "Edge"};

        osComboBox = new JComboBox<>(osOptions);
        browserComboBox = new JComboBox<>(browserOptions);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Operating System:"));
        panel.add(osComboBox);
        panel.add(new JLabel("Browser:"));
        panel.add(browserComboBox);

        add(panel);
        setSize(400, 200);
        setLayout(new FlowLayout());
        setVisible(true);

    
           
        

            
          browserComboBox.addActionListener(e -> {
            
           
     

    });
        }

    }