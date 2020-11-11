package ch06;

import edu.princeton.stdlib.StdIn;
import edu.princeton.stdlib.StdOut;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

/**
 * Berechnung am Dreieck
 */
public class Triangle {

    public static int getInt(String prompt) {
        int result;
        while (true) {
            try {
                StdOut.print(prompt);
                result = StdIn.readInt();
                break;
            } catch (Exception ignore) {
            }
        }
        return result;
    }

    public static void main(String[] args) {
        StdOut.println("Berechnungen am Dreieck:\n");
        int a = getInt("\tLänge a: ");
        int b = getInt("\tLänge b: ");
        StdOut.println("\n\tLänge c: " + sqrt(pow(a, 2) + pow(b, 2)));
    }
}
