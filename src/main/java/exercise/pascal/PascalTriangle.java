package exercise.pascal;

import edu.princeton.cs.stdlib.StdIn;
import edu.princeton.cs.stdlib.StdOut;

/**
 * <b>Aufgabe</b>
 *
 * <p>
 * Dieses Programm stellt das Pascal'sche Dreieck dar.
 * </p>
 *
 * <pre>
 * $ java PascalTriangle
 * Enter a number: 5
 *     1
 *    1 1
 *   1 2 1
 *  1 3 3 1
 * 1 4 6 4 1
 * </pre>
 */
public class PascalTriangle {

    public static void main(String[] args) {

        StdOut.print("Enter a number: ");
        var number = StdIn.readInt();

        var array = new int[number][number];

        for (var row = 0; row < number; row++) {
            for (var col = 0; col < (row + 1); col++) {
                if (col == 0)
                    // Schreiben der Leerzeichen
                    for (var i = 0; i < number - (row + 1); i++)
                        StdOut.print(" ");

                // Füllen des Arrays mit den korrekzten Zahlen
                array[row][col] = (row != 0 && col != 0)
                        ? array[row - 1][col - 1] + array[row - 1][col]
                        : 1;

                // Ausgeben des Arrays
                if (array[row][col] != 0)
                    StdOut.print(array[row][col] + " ");
            }
            StdOut.println();
        }
    }
}
