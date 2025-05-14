package aufgaben.a3_24;

import static edu.stdlib.IOTools.*;

/**
 * Schreiben Sie ein Programm, das mit Hilfe geschachtelter Schleifen ein
 * aus * -Zeichen zusammengesetztes Dreieck auf der Konsole ausgibt. Die
 * Benutzerin bzw. der Benutzer soll vorher nach der Anzahl der Zeilen gefragt
 * werden. Beispiel für den Programmablauf:
 * <p>
 * Anzahl der Zeilen: 5
 * *
 * **
 * ***
 * ****
 * *****
 */
public class Aufgabe {

    public static void main(String[] args) {

        int rows = readInt("Anzahl der Zeilen: ");

        // Dreieck mit geschachtelten Schleifen ausgeben
        for (int i = 1; i <= rows; i++) {
            // Innere Schleife zur Ausgabe der Sternchen pro Zeile
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Zeilenumbruch nach jeder Zeile
            System.out.println();
        }
    }
} 
