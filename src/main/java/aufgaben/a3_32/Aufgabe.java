package aufgaben.a3_32;

import static edu.stdlib.IOTools.*;

public class Aufgabe {

    public static void main(String[] args) {

        int height = readInteger("Anzahl der Zeilen: ");

        // Ausgabe eines Musters mit der angegebenen Höhe
        for (int i = 1; i <= height; i++) {
            // Leerzeichen vor den Sternchen ausgeben (abnehmend)
            for (int j = 1; j <= height - i; j++) {
                System.out.print(" ");
            }
            
            // Sternchen ausgeben (zunehmend)
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            
            // Zeilenumbruch nach jeder Zeile
            System.out.println();
        }
    }
}
