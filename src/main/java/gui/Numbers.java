package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Stack;

/**
 * Diese Klasse stellt die Zahlen 0..9 in einer schachbrettähnlichen
 * Form dar.
 */
public class Numbers extends JFrame {

    public Numbers(String title) {
        super(title);
        initGUI();
    }

    /**
     * Initialisieren aller Komponenten auf den GUI.
     */
    private void initGUI() {

        setLayout(new GridLayout(4, 1));

        int number = 1;
        Stack<JPanel> stack = new Stack<>();

        while (number < 10) {
            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(1, 3));
            for (int i = number; i < number + 3; i++) {
                panel.add(new JButton("" + i));
            }
            stack.push(panel);
            number += 3;
        }

        while (!stack.isEmpty())
            add(stack.pop());

        add(new JButton("0"));

        // Was machen wir, wenn ein Window-Ereignis eintritt?
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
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
}
