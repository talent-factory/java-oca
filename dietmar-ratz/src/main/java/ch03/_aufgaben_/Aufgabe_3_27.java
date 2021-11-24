package ch03._aufgaben_;

import stdlib.IOTools;

import java.io.PrintStream;

/**
 * Schreiben Sie ein Programm, das eine positive ganze Zahl einliest, sie in
 * ihre Ziffern zerlegt und die Ziffern in umgekehrter Reihenfolge als Text
 * ausgibt. Verwenden Sie dabei eine while-Schleife und eine switch-Anweisung.
 *
 * Beispiel für den Programmablauf:
 */
public class Aufgabe_3_27 {

    private final static PrintStream out = System.out;

    public static void main(String[] args) {

        int number = IOTools.readInt("Positive ganze Zahl: ");

        System.out.print("Zerlegt rückwaerts:  ");
        while (number > 0 ) {

            int reminder = number % 10;
            switch (reminder) {
                case 0 -> out.print("null ");
                case 1 -> out.print("eins ");
                case 2 -> out.print("zwei ");
                case 3 -> out.print("drei ");
                case 4 -> out.print("vier ");
                case 5 -> out.print("fünf ");
                case 6 -> out.print("sechs ");
                case 7 -> out.print("sieben ");
                case 8 -> out.print("acht ");
                case 9 -> out.print("neun ");
            }
            number /= 10;
        }
    }
}
