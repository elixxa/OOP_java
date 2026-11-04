package andr.praktika3.pr33;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame {

    private JTextField display;

    private double firstNumber;
    private String operation = "";
    private boolean newNumber = true;

    public Calculator() {
        setTitle("Simple Calculator");
        setSize(350, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setHorizontalAlignment(JTextField.RIGHT);

        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };

        for (String text : buttons) {

            JButton button = new JButton(text);
            panel.add(button);

            button.addActionListener(new ActionListener() {

                @Override
                public void actionPerformed(ActionEvent e) {

                    String command = e.getActionCommand();

                    if (command.matches("[0-9.]")) {

                        if (newNumber) {
                            display.setText("");
                            newNumber = false;
                        }

                        display.setText(display.getText() + command);

                    } else if (command.equals("+")
                            || command.equals("-")
                            || command.equals("*")
                            || command.equals("/")) {

                        firstNumber =
                                Double.parseDouble(display.getText());

                        operation = command;
                        newNumber = true;

                    } else if (command.equals("=")) {

                        double secondNumber =
                                Double.parseDouble(display.getText());

                        double result = 0;

                        switch (operation) {

                            case "+":
                                result = firstNumber + secondNumber;
                                break;

                            case "-":
                                result = firstNumber - secondNumber;
                                break;

                            case "*":
                                result = firstNumber * secondNumber;
                                break;

                            case "/":
                                result = firstNumber / secondNumber;
                                break;
                        }

                        display.setText(String.valueOf(result));
                        newNumber = true;
                    }
                }
            });
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Calculator();
    }
}