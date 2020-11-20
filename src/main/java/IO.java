import edu.princeton.stdlib.StdIn;
import edu.princeton.stdlib.StdOut;

/**
 * Statische Hilfsmethoden zum Einlesen von Zahlen.
 */
public class IO {

    public static int readInt(String prompt) {
        int value;
        while (true) {
            StdOut.print(prompt);
            try {
                value = StdIn.readInt();
                break;
            } catch (Exception ignored) {
            }
        }
        return value;
    }

    public static void main(String[] args) {
        int value = readInt("Bitte Zahl eingeben: ");
        System.out.println("Zahl: " + value);
    }
}
