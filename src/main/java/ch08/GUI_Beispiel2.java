package ch08;// Das erste GUI-Programm mit Ereignisbehandlung

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class GUI_Beispiel2 extends JFrame {

    // Der Konstruktor legt drei Schaltflächen an
    GUI_Beispiel2(String titel) {

        super(titel);

        // Schaltflächen erzeugen
        JButton hansel = new JButton("Hänsel");
        JButton and = new JButton("und");
        JButton gretel = new JButton("Gretel");

        // Einen Layout-Manager zum Anordnen der Schalter festlegen
        setLayout(new FlowLayout());

        // Schaltflächen zum Frame hinzufügen
        add(hansel);
        add(and);
        add(gretel);

        // den Frame bei einem WindowListener anmelden
        addWindowListener(new MyWindowListener());

        /*
         * ActionListener für die Schaltflächen registrieren. Es wird jedes Mal eine neue
         * Instanz angelegt. Man kann aber auch eine Instanz mehrfach verwenden.
         */
        hansel.addActionListener(e -> System.exit(0));

        ActionListener listener = new MyActionListener();

        and.addActionListener(listener);
        gretel.addActionListener(listener);
    }

    public static void main(String[] args) {

        // Eine Instanz der Klasse anlegen und anzeigen
        GUI_Beispiel2 fenster = new GUI_Beispiel2("GUI mit Ereignisbehandlung");

        fenster.pack();
        fenster.setVisible(true);
    }

    private static class MyWindowListener extends WindowAdapter {
        public void windowIconified(WindowEvent e) {
            System.exit(0);   // Das Programm beenden
        }
    }

    private static class MyActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.out.println("Ereignis hat stattgefunden.");
        }
    }

}
