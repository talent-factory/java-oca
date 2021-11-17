package loops;

import stdlib.IOTools;

import static java.lang.System.out;

public class WhileLoop {

    public static void main(String[] args) {

        int value = IOTools.readInt("Bitte eine ganze Zahl eingeben: ");

        /*
         * Ausgeben der Zahlen (eine Zahl pro Zeile) 0 .. value -1
         */

        int i = 0;

        // 0 .. n
        while (i < value) {
            out.print(i++ + " ");
        }
        out.println("\nDone.");
    }
}
