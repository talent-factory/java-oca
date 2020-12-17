package gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Stack;

public class Operations implements ActionListener {

    /**
     * Dies ist unser UPN Stack für die Rechenoperationen.
     */
    private final Stack<Double> register = new Stack<>();

    /**
     * Dieses Feld beinhaltet unsere Resultat der Rechnung. Der Benutzer hat
     * auch die Möglichkeit, an dieser Stelle über die Tastatur einen Wert
     * einzugeben und mit er [Return] Taste den Wert im Register (Stack) zu
     * speichern.
     */
    private final JTextField display;

    public Operations(JTextField display) {
        this.display = display;
    }

    /**
     * Diese Methode kommt zum Einsatz, sobald eine Taste mit einer Ziffer
     * betätigt wird. Der aktuell dargestellte Wert wird durch die Zahl der
     * gedrückten Taste ergänzt.
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        Object source = e.getSource();
        if (source instanceof JButton) {

            String displayValue = display.getText();
            double newValue = (displayValue.equals(""))
                    ? 0.0 : Double.parseDouble(displayValue);

            String command = e.getActionCommand();
            switch (command) {
                case "+" -> addOperation();
                case "Enter" -> enterValue();
                case "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" -> {
                    newValue = newValue * 10.0 + Double.parseDouble(e.getActionCommand());
                    if (!register.empty())
                        register.pop();
                    register.push(newValue);
                    display.setText("" + register.peek());
                }
                default -> System.out.println(command);
            }

        } else if (source instanceof JTextField) {
            enterValue();
        }

    }

    /**
     * Speichert den aktuellen Wert im Display im Register,
     */
    private void enterValue() {
        register.push(Double.parseDouble(display.getText()));
        display.setText("");
    }

    /**
     * Zählt die Werte [x,y] des Registers zusammen.
     */
    private void addOperation() {
        register.push(register.pop() + register.pop());
        display.setText("" + register.peek());
    }

}
