package stdlib;

import edu.princeton.cs.stdlib.StdIn;
import edu.princeton.cs.stdlib.StdOut;

import java.util.InputMismatchException;

public class StdInput {

    /**
     * Einlesen einer Zahl vom Typ {@code double}.
     *
     * @param prompt Eingabeaufforderung
     * @return eingelesener Wert
     */
    public static double readDouble(String prompt) {
        while (true) {
            try {
                StdOut.print(prompt);
                return StdIn.readDouble();
            } catch (InputMismatchException ignored) {
            }
        }
    }

}
