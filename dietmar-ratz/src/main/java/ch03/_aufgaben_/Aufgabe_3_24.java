package ch03._aufgaben_;

import stdlib.StdIn;
import stdlib.StdOut;

/**
 * Schreiben Sie ein Programm, das mit Hilfe geschachtelter Schleifen ein
 * aus * -Zeichen zusammengesetztes Dreieck auf der Konsole ausgibt. Die
 * Benutzerin bzw. der Benutzer soll vorher nach der Anzahl der Zeilen gefragt
 * werden. Beispiel für den Programmablauf:
 *
 * Anzahl der Zeilen: 5
 * *
 * **
 * ***
 * ****
 * *****
 */
public class Aufgabe_3_24 {

    public static void main(String[] args) {

        StdOut.print("Anzahl der Zeilen: ");
        int rows = StdIn.readInt();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < i + 1; j++)
                StdOut.print("*");
            StdOut.println();
        }
    }
}
