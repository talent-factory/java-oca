package calculator;

import javax.swing.*;
import java.awt.*;
import java.util.Stack;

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

    private char operator;
    private boolean foundDecimalPoint = false;

    private final Stack<Double> register = new Stack<>();
    {
        register.push(0.0);
    }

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
        JPanel buttonPanel = new JPanel(new GridLayout(LABELS.length, LABELS[0].length));

        for (String[] buttonText : LABELS) {
            for (String text : buttonText) {
                JButton button = new JButton(text);
                button.setFont(FONT);
                buttonPanel.add(button);
                button.addActionListener(event ->
                {
                    String command = event.getActionCommand();
                    updateDisplayField(command);
                });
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

        char c = actionCommand.charAt(0);
        String displayNumber;

        // TODO
        //   Aktuell findet noch keine Berechnung statt. Es wird lediglich der
        //   ganzzahlige Wert dargestellt.
        if (Character.isDigit(c)) {
            displayNumber = display.getText() + c;
            display.setText(displayNumber);
            register.pop(); // Löschen und überschreiben des letzen Wertes
            register.push(Double.parseDouble(displayNumber));
        } else if (c == '.') {
            if (!foundDecimalPoint) {
                displayNumber = display.getText() + c;
                display.setText(displayNumber);
                foundDecimalPoint = true;
            }

        } else if (c == '=') {
            switch (operator) {
                case '+' -> display.setText("" + (register.pop() + register.pop()));
                case '-' -> display.setText("" + (register.pop() - register.pop()));
                case '*' -> display.setText("" + (register.pop() * register.pop()));
                case '/' -> display.setText("" + (register.pop() / register.pop()));
            }
        } else {
            operator = c;
            display.setText("");
        }
    }

}
