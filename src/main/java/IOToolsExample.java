import java.io.PrintStream;

import static stdlib.IOTools.readDouble;

public class IOToolsExample {

    private static final PrintStream out = System.out;

    public static void main(String[] args) {

        double a = readDouble("Bitte gib die Länge 'a' ein: ");
        double b = readDouble("Bitte gib die Länge 'b' ein: ");
        double c = readDouble("Bitte gib die Länge 'c' ein: ");

        if (a == 0.0) {
            a = Math.sqrt(Math.pow(c, 2) - Math.pow(b, 2));
            out.println("a = " + a);
        }

        if (b == 0.0) {
            b = Math.sqrt(Math.pow(c, 2) - Math.pow(a, 2));
            out.println("b = " + b);
        }

        if (c == 0.0) {
            c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
            out.println("c = " + c);
        }

        out.println("alpha = " + Math.toDegrees(Math.asin(a/c)));
        out.println("beta = " + Math.toDegrees(Math.asin(b/c)));
    }
}
