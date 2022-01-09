package exercise;

import edu.princeton.cs.stdlib.StdIn;
import edu.princeton.cs.stdlib.StdOut;

/**
 * <b>Aufgabe 2:    </b>
 * <p>
 * Das Programm solle ein binäres Dreieck erstellen. Die Zeichen '1' und '0'
 * sollen abwechselnd dargestellt werden, wobei wir mit der '1' starten.
 * <p>
 *
 * <pre>
 * $ java BinaryTriangle
 * Enter a number: 7
 * 1
 * 01
 * 010
 * 1010
 * 10101
 * 010101
 * 0101010
 * </pre>
 */
public class BinaryTriangle {

    public static void main(String[] args) {

        StdOut.print("Enter a number: ");
        var number = StdIn.readInt();

        var flag = false;
        for (var y = 0; y < number; y++) {
            for (var x = 0; x < (y + 1); x++) {
                //noinspection AssignmentUsedAsCondition
                StdOut.print((flag = !flag) ? '1' : '0');
            }
            StdOut.println();
        }
    }
}
