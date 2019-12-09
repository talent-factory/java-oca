package ch08;

import javax.swing.*;
import java.awt.*;

public class GUI_Beispiel extends JFrame {

    // Der Konstruktor legt drei Schaltflächen an
    public GUI_Beispiel(String titel) {

        super(titel); // Fenstertitel

        // Schaltflächen erzeugen
        JButton hansel = new JButton("Hänsel");
        JButton and = new JButton("und");
        JButton gretel = new JButton("Gretel");

        // Einen Layout-Manager zum Anordnen der Schalter festlegen
        setLayout(new FlowLayout());

        // zum JFrame hinzufügen
        add(hansel);
        add(and);
        add(gretel);
    }

    public static void main(String[] args) {
        // eine Instanz der Fensterklasse anlegen
        GUI_Beispiel fenster = new GUI_Beispiel("Erstes GUI-Programm");

        fenster.pack();
        fenster.setVisible(true);
    }
}
