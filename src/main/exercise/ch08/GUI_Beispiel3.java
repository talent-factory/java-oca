package ch08;// Das erste GUI-Programm mit Ereignisbehandlung

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI_Beispiel3 extends JFrame {

    JButton hansel, and, gretel;

    // der Konstruktor legt drei Schaltfl�chen an
    GUI_Beispiel3(String titel) {
        super(titel);

        // Schaltflächen erzeugen
        hansel = new JButton("Hänsel");
        and = new JButton("und");
        gretel = new JButton("Gretel");


        // Einen Layout-Manager zum Anordnen der Schalter festlegen
        setLayout(new FlowLayout());

        // Schaltflächen zum Frame hinzufügen
        add(hansel);
        add(and);
        add(gretel);

        // Anwendung schliessen, wenn Fenster geschlossen wird
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // ActionListener für die Schaltflächen registrieren
        // Es wird jedes Mal eine neue Instanz angelegt. Man
        // kann aber auch eine Instanz mehrfach verwenden
        hansel.addActionListener(new MeinActionLauscher());
        and.addActionListener(new MeinActionLauscher());
        gretel.addActionListener(new MeinActionLauscher());
    }

    public static void main(String[] args) {
        // eine Instanz der Klasse anlegen und anzeigen
        GUI_Beispiel3 fenster = new GUI_Beispiel3("GUI mit Ereignisbehandlung");
        fenster.pack();
        fenster.setVisible(true);
    }

    // Die eigenen Adapter- und Listener-Klassen als
    // innere Klassen innerhalb der Klasse
    // GUI_Beispiel3 definieren
    class MeinActionLauscher implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            // Titel ändern
            hansel.setText("verirrten");
            and.setText("sich");
            gretel.setText("im Wald");
        }
    }
}
