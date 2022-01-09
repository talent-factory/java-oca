package exercise;

import edu.princeton.cs.stdlib.StdIn;
import edu.princeton.cs.stdlib.StdOut;

/**
 * <b>Aufgabe 1:</b>
 * <p>Überprüfen Sie, ob die eingegebene Nummer
 * gerade oder ungerade ist.</p>
 */
public class OddEven {

    /**
     * Start unseres Programmes.
     *
     * @param args wird nicht verwendet
     */
    public static void main(String[] args) {

        StdOut.print("Enter a Number: ");
        int number = StdIn.readInt();

        StdOut.print("Entered Number is: ");
        StdOut.print((number % 2 != 0) ? "Odd" : "Even");
    }
}
