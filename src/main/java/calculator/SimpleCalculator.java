package calculator;

import javax.swing.*;
import java.awt.*;

/**
 * Einfacher Taschenrechner
 */
public class SimpleCalculator {

    // Beschriftung alle Knöpfe
    public static final String[][] LABELS = {
            {"7", "8", "9", "+"},
            {"4", "5", "6", "-"},
            {"1", "2", "3", "*"},
            {"0", ".", "/", "="}
    };

    // Verwendete Schriftart
    public static final Font FONT = new Font(Font.SANS_SERIF, Font.BOLD, 24);

    // Anzeigefeld des Rechners
    private JTextField display;

    private boolean done = false; // FALSE, wenn das Resultat vorliegt

    // Ausgewählte Rechenoperation (+, -, *, /)
    private char operator;

    // Zwischenspeicer
    private double register = 0.0;

    /**
     * Starten des einfachen Rechners.
     *
     * @param args werden nicht verwendet
     */
    public static void main(String[] args) {
        SimpleCalculator calculator = new SimpleCalculator();
        SwingUtilities.invokeLater(calculator::createAndShowGui);
    }

    /**
     * Erstellen des GUI's mit all seinen Komponenten.
     */
    private void createAndShowGui() {
        display = new JTextField(10);
        display.setFont(FONT.deriveFont(Font.PLAIN));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        // display.setText("0.0");

        JPanel buttonPanel = new JPanel(new GridLayout(LABELS.length, LABELS[0].length));

        for (String[] buttonText : LABELS) {
            for (String text : buttonText) {
                JButton button = new JButton(text);
                button.setFont(FONT);
                buttonPanel.add(button);
                button.addActionListener(event -> updateDisplayField(event.getActionCommand())
                );
            }
        }

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(display, BorderLayout.PAGE_START);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        JFrame frame = new JFrame("SimpleCalculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(mainPanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    /**
     * Aktualisieren der Anzeige.
     *
     * @param actionCommand Inhalt der gedrückten Taste
     */
    private void updateDisplayField(String actionCommand) {

        // double value = Double.parseDouble(display.getText());
        char enteredCharacter = actionCommand.charAt(0);

        if (Character.isDigit(enteredCharacter) || enteredCharacter == '.') {
            if (!done) {
                display.setText(display.getText() + enteredCharacter);
            } else {
                done = false;
                register = Double.parseDouble(display.getText());
                display.setText("" + enteredCharacter);
            }

        } else if (isOperator(enteredCharacter)) {
            // Der Anwender hat einen Operator eingegeben
            operator = enteredCharacter;
            if (!done) {
                register = Double.parseDouble(display.getText());
                done = !done;
            }
            display.setText("");

        } else if (enteredCharacter == '=') {
            // Berechnen des Resultates
            double value = Double.parseDouble(display.getText());
            value = switch (operator) {
                case '+' -> register + value;
                case '-' -> register - value;
                case '*' -> register * value;
                case '/' -> register / value;
                default -> throw new IllegalStateException("Unexpected value: " + operator);
            };
            done = true;
            register = value;
            display.setText("" + value);
        }

    }

    /**
     * Überprüfen, ob es sich bei dem Zeichen um einen Operator handelt.
     *
     * @param character zu überprüfendes Zeichen
     * @return True, falls es sich um einen Operatoren handelt
     */
    private boolean isOperator(char character) {
        return (character == '+' ||
                character == '-' ||
                character == '*' ||
                character == '/');
    }

}
