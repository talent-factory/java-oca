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

        System.out.print("Anzahl der Zeilen: ");
        int rows = IOTools.readInt();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < i + 1; j++)
                System.out.print("*");
            System.out.println();
        }
    }
} 
