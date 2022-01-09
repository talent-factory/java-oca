package exercise;

import edu.princeton.cs.stdlib.StdIn;
import edu.princeton.cs.stdlib.StdOut;

/**
 * <b>Aufgabe</b>
 * <p>
 * Einlesen einer ganzen Zahl (int) und ausgeben dieser Zahl in
 * umgekehrter Reihenfolge. Der vorgegebene Code darf nicht verändert
 * werden.
 * <p>
 *
 * <pre>
 * $ java ReverseNumber
 * Enter a number: 673251
 * Reverse of entered number: 152376
 * </pre>
 */
public class ReverseNumber {

    public static void main(String[] args) {

        int number, reverse = 0;

        StdOut.print("Enter a number: ");
        number = StdIn.readInt();

        while (number > 0) {
            reverse = (reverse * 10) + number % 10;
            number /= 10;
        }

        StdOut.println("Reverse of entered number: " + reverse);
    }
}
