package ch07;// Einsatz des Zufallszahlengenerators

import java.util.Random;

class Lotto {

    public static void main(String[] args) {

        int zahl;
        int anzahl = 0;
        Random generator = new Random();

        System.out.println("\n Die Ziehung der Lottozahlen \n");

        while (anzahl++ < 6) {

            // Zahl zwischen 0 (inkl.) und 50 (exkl.)
            zahl = generator.nextInt(49) + 1;

            // Zahl ausgeben
            System.out.println(" Gezogene Zahl: " + zahl);
        }
    }
}
