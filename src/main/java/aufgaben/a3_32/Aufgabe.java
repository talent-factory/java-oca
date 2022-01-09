package aufgaben.a3_32;

import static edu.stdlib.IOTools.*;

public class Aufgabe {

    public static void main(String[] args) {

        int row, col;
        int height;

        height = readInteger("Anzahl der Zeilen: ");

        for (row = 0; row < height; row++) {

            System.out.printf("%" + (height - row) + "s", " ");
            for (col = 0; col < 2 * row - 1; col++)
                System.out.print("*");

            System.out.println();
        }

        System.out.printf("%" + (height) + "s", "I");
    }
}
