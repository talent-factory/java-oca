package loops;

import stdlib.IOTools;

import static java.lang.System.out;

public class ForLoop {

    public static void main(String[] args) {

        int value = IOTools.readInt("Bitte eine ganze Zahl eingeben: ");

        /*
         * Ausgeben der Zahlen (eine Zahl pro Zeile) 0 .. value -1
         */
        for (int i = 0; i < value; i++) {
            out.print(i + "-");
        }

        out.println("\nDone.");
    }
}
