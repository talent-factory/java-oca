package gui;

import lombok.extern.java.Log;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Diese Klasse stellt die Zahlen 0..9 in einer schachbrettähnlichen
 * Form dar.
 */
@Log
public class Numbers extends JFrame {

    /**
     * Dieses Feld beinhaltet unsere Resultat der Rechnung. Der Benutzer hat
     * auch die Möglichkeit, an dieser Stelle über die Tastatur einen Wert
     * einzugeben und mit er [Return] Taste den Wert im Register (Stack) zu
     * speichern.
     */
    private final JTextField display = new JTextField();
    private final Operations operations = new Operations(display);

    /**
     * Konstruktor unseres UPN Rechners.
     *
     * @param title Titel des Rechners
     */
    public Numbers(String title) {
        super(title);
        initGUI();
    }

    /**
     * Initialisieren aller Komponenten auf den GUI.
     */
    private void initGUI() {

        GridBagLayout layout = new GridBagLayout();
        GridBagConstraints constraints = new GridBagConstraints();

        setFont(new Font("SansSerif", Font.PLAIN, 14));
        setLayout(layout);

        constraints.fill = GridBagConstraints.BOTH;

        constraints.weightx = 0.0;
        constraints.gridwidth = GridBagConstraints.REMAINDER; //end row
        makeLabel(layout, constraints);

        constraints.weightx = 1.0;
        constraints.gridwidth = 1;
        makeButton("7", layout, constraints);
        makeButton("8", layout, constraints);
        makeButton("9", layout, constraints);
        makeButton(" ", layout, constraints);
        constraints.gridwidth = 0;
        makeButton(" ", layout, constraints);

        constraints.gridwidth = 1;
        makeButton("4", layout, constraints);
        makeButton("5", layout, constraints);
        makeButton("6", layout, constraints);
        makeButton("*", layout, constraints);
        constraints.gridwidth = 0;
        makeButton("/", layout, constraints);

        constraints.gridwidth = 1;
        makeButton("1", layout, constraints);
        makeButton("2", layout, constraints);
        makeButton("3", layout, constraints);
        makeButton("+", layout, constraints);
        constraints.gridwidth = 0;
        makeButton("-", layout, constraints);

        constraints.gridwidth = 2;
        makeButton("0", layout, constraints);
        constraints.gridwidth = 1;
        makeButton(".", layout, constraints);
        constraints.gridwidth = 0;
        makeButton("Enter", layout, constraints);

        // Was machen wir, wenn ein Window-Ereignis eintritt?
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    private void makeButton(
            String name,
            GridBagLayout layout,
            GridBagConstraints constraints) {
        JButton button = new JButton(name);
        button.addActionListener(operations);
        layout.setConstraints(button, constraints);
        add(button);
    }

    private void makeLabel(
            GridBagLayout layout,
            GridBagConstraints constraints) {
        display.setFont(new java.awt.Font("Tahoma", Font.BOLD, 20));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.addActionListener(operations);
        layout.setConstraints(display, constraints);
        add(display);
    }

    /**
     * Hauptmethode zum Starten unseres Programmes.
     *
     * @param args wird nicht verwendet.
     */
    public static void main(String[] args) {
        Numbers numbers = new Numbers("UPN Rechner");

        numbers.setResizable(false);
        numbers.pack();

        numbers.setVisible(true);
    }

}

