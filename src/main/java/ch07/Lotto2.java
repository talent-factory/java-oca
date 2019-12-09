package ch07;// Verbesserung von Lotto.java: Keine Doubletten

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

class Lotto2 {

    public static void main(String[] args) {

        boolean eingefuegt;
        int zahl, anzahl = 0;

        Random generator = new Random();
        Set<Integer> gezogen = new HashSet<>();

        System.out.println("\n Die Ziehung der Lottozahlen \n");

        while (anzahl < 6) {

            zahl = generator.nextInt(49) + 1;

            // versuchen, die Zahl in die Menge einzufuegen
            // falls nicht moeglich -> neue Zahl erzeugen
            eingefuegt = gezogen.add(zahl);

            if (!eingefuegt)    // schon vorhanden -> neuer Versuch
                continue;

            // Zahl ausgeben
            System.out.println(" Gezogene Zahl: " + zahl);

            anzahl++;
        }
    }
}
