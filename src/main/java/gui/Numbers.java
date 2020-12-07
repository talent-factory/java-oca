package gui;

import lombok.extern.java.Log;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Stack;

/**
 * Diese Klasse stellt die Zahlen 0..9 in einer schachbrettähnlichen
 * Form dar.
 */
@Log
public class Numbers extends JFrame implements ActionListener {

    /**
     * Dieses Label beinhaltet unsere Resultat der Rechnung.
     */
    private final JLabel display = new JLabel();

    public Numbers(String title) {
        super(title);
        initGUI();
    }

    /**
     * Initialisieren aller Komponenten auf den GUI.
     */
    private void initGUI() {

        setLayout(new GridLayout(5, 1));
        Stack<JPanel> stack = new Stack<>();

        display.setFont(new java.awt.Font("Tahoma", Font.BOLD, 20));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        add(display);

        int number = 1;
        while (number < 10) {
            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(1, 3));
            for (int i = number; i < number + 3; i++) {
                addButton(panel, i);
            }
            stack.push(panel);
            number += 3;
        }

        while (!stack.isEmpty())
            add(stack.pop());

        addButton(this, 0);

        // Was machen wir, wenn ein Window-Ereignis eintritt?
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    /**
     * Fügt dem Container einen Knopft mit der angegebenen Zahl hinzu.
     *
     * @param container auf welchem der Knopf positioniert werden soll
     * @param number    darzustellende Zahl
     */
    private void addButton(Container container, int number) {
        JButton button = new JButton("" + number);
        button.addActionListener(this);
        container.add(button);
    }

    /**
     * Hauptmethode zum Starten unseres Programmes.
     *
     * @param args wird nicht verwendet.
     */
    public static void main(String[] args) {
        Numbers numbers = new Numbers("Meine Nummern");

        numbers.pack();
        numbers.setVisible(true);
    }

    /**
     * Diese Klasse kommt zum Einsatz, sobald eine Taste mit einer Ziffer
     * betätigt wird. Der aktuell dargestellte Text wird durch die Zahl der
     * gedrückten Teste ergänzt.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        display.setText(display.getText() + e.getActionCommand());
    }
}

