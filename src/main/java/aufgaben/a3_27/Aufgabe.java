package aufgaben.a3_27;

import static edu.stdlib.IOTools.*;

public class Aufgabe {

    public static void main(String[] args) {

        int number = readInt("Positive ganze Zahl: ");

        System.out.print("Zerlegt rückwärts:  ");

        // Zahl in einzelne Ziffern zerlegen und rückwärts ausgeben
        if (number == 0) {
            // Sonderfall: Zahl ist 0
            System.out.print("0");
        } else {
            // Zahl in einzelne Ziffern zerlegen und rückwärts ausgeben
            while (number > 0) {
                int digit = number % 10;  // Letzte Ziffer extrahieren
                System.out.print(digit + " ");  // Ziffer ausgeben
                number /= 10;  // Letzte Ziffer entfernen
            }
        }
    }
}
