package ch08;// Das erste GUI-Programm mit Ereignisbehandlung

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class GUI_Beispiel4 extends JFrame {
    JButton hansel, m_und, m_gretel;

    // der Konstruktor legt drei Schaltflächen an
    GUI_Beispiel4(String titel) {
        super(titel);

        // Schaltflächen erzeugen
        hansel = new JButton("Hänsel");
        m_und = new JButton("und");
        m_gretel = new JButton("Gretel");


        // Einen Layout-Manager zum Anordnen der Schalter festlegen
        setLayout(new FlowLayout());

        // Schaltflächen zum Frame hinzufügen
        add(hansel);
        add(m_und);
        add(m_gretel);

        // Anwendung schliessen, wenn Fenster geschlossen wird
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // ActionListener für die Schaltflächen registrieren
        // Es wird jedes Mal eine neue Instanz angelegt. Man
        // kann aber auch eine Instanz mehrfach verwenden
        hansel.addMouseListener(new MyMouseListener());
        m_und.addMouseListener(new MyMouseListener());
        m_gretel.addMouseListener(new MyMouseListener());
    }

    public static void main(String[] args) {
        // eine Instanz der Klasse anlegen und anzeigen
        GUI_Beispiel4 fenster = new GUI_Beispiel4("GUI mit Ereignisbehandlung");
        fenster.pack();
        fenster.setVisible(true);
    }

    private static class MyMouseListener implements MouseListener {

        public void mouseClicked(MouseEvent e) {
            // einmal piepen
            Toolkit.getDefaultToolkit().beep();
        }

        public void mouseEntered(MouseEvent e) {
        }

        public void mouseExited(MouseEvent e) {
        }

        public void mousePressed(MouseEvent e) {
        }

        public void mouseReleased(MouseEvent e) {
        }
    }
}
