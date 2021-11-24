package exercise.pascal;

import edu.princeton.stdlib.StdIn;
import edu.princeton.stdlib.StdOut;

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

        for (var y = 0; y < number; y++) {
            for (var x = 0; x < (y + 1); x++) {
                if (x == 0)
                    // Schreiben der Leerzeichen
                    for (var i = 0; i < number - (y + 1); i++)
                        StdOut.print(" ");

                // Füllen des Arrays mit den korrekzten Zahlen
                array[y][x] = (y != 0 && x != 0)
                        ? array[y - 1][x - 1] + array[y - 1][x]
                        : 1;

                // Ausgeben des Arrays
                if (array[y][x] != 0)
                    StdOut.print(array[y][x] + " ");
            }
            StdOut.println();
        }
    }
}
