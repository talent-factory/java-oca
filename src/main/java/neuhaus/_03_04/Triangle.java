package neuhaus._03_04;

import edu.princeton.cs.stdlib.StdIO;
import edu.princeton.cs.stdlib.StdOut;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class Triangle {

    public static void main(String[] args) {

        log.error("Programm gestartet.");

        int value = (StdIO.isNumeric(args[0]))
                ? Integer.parseInt(args[0])
                : StdIO.readInt("Zahl eingeben: ");

        for (int row = 0; row < value; row++) {
            // Leerzeichen vor den Sternen einfügen
            for (int i = row; i < value - 1; i++)
                StdOut.print(" ");

            for (int column = 0; column < row + 1; column++) {
                StdOut.print("* ");
            }
            StdOut.println();
        }
    }
}
