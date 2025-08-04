import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Calculator extends JFrame {
    
    private JTextField textField;
    private String operator;
    private double result;
    private boolean calculating;

    public Calculator() {
        setTitle("Calculator");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        textField = new JTextField();
        textField.setEditable(false);
        textField.setHorizontalAlignment(JTextField.RIGHT);
        textField.setFont(new Font("Arial", Font.BOLD, 20));
        textField.setBackground(Color.WHITE);
        add(textField, BorderLayout.NORTH);
        
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4));
        
        for (String button : buttons) {
            JButton btn = new JButton(button);
            btn.addActionListener(new ButtonClickListener());
            buttonPanel.add(btn);
        }
        
        add(buttonPanel, BorderLayout.CENTER);
    }

    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String buttonText = e.getActionCommand();
            if ("0123456789.".contains(buttonText)) {
                textField.setText(textField.getText() + buttonText);
            } else if ("+-*/".contains(buttonText)) {
                if (operator != null && calculating) {
                    double secondOperand = Double.parseDouble(textField.getText());
                    switch (operator) {
                        case "+":
                            result += secondOperand;
                            break;
                        case "-":
                            result -= secondOperand;
                            break;
                        case "*":
                            result *= secondOperand;
                            break;
                        case "/":
                            result /= secondOperand;
                            break;
                    }
                    textField.setText(String.valueOf(result));
                    calculating = false;
                }
                operator = buttonText;
                calculating = true;
            } else if ("=".equals(buttonText)) {
                calculate();
            }
        }

        private void calculate() {
            if (operator != null && calculating) {
                double secondOperand = Double.parseDouble(textField.getText());
                switch (operator) {
                    case "+":
                        result += secondOperand;
                        break;
                    case "-":
                        result -= secondOperand;
                        break;
                    case "*":
                        result *= secondOperand;
                        break;
                    case "/":
                        result /= secondOperand;
                        break;
                }
                textField.setText(String.valueOf(result));
                calculating = false;
            } else {
                result = Double.parseDouble(textField.getText());
                calculating = true;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculator calculator = new Calculator();
            calculator.setVisible(true);
        });
    }
}

