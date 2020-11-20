import edu.princeton.stdlib.StdIn;
import edu.princeton.stdlib.StdOut;

/**
 * Statische Hilfsmethoden zum Einlesen von Zahlen.
 */
public class IO {

    public static double readDouble(String prompt) {
        StdOut.print(prompt);
        return StdIn.readDouble();
    }

    public static int readInt(String prompt) {
        StdOut.print(prompt);
        return StdIn.readInt();
    }

}
