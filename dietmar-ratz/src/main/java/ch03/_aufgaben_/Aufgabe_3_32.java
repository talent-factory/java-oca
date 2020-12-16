package ch03._aufgaben_;

import stdlib.IOTools;

/**
 * <b>Aufgabe 3.32</b>
 *
 * <p>Schreiben Sie ein Programm, das einen Weihnachtsbaum mit Hilfe von for
 * Schleifen zeichnet. Lesen Sie die gewünschte Höhe des Baumes von der Tastatur
 * ein, und geben Sie entsprechend einen Baum aus.</p>
 *
 * Anzahl der Zeilen: 7
 *
 *       *
 *      ***
 *     *****
 *    *******
 *   *********
 *  ***********
 *       I
 */
public class Aufgabe_3_32 {

    public static void main(String[] args) {

        int row, col;
        int height;

        height = IOTools.readInteger("Anzahl der Zeilen: ");

        for (row = 0; row < height; row++) {

            System.out.printf("%" + (height - row) + "s", " ");
            for (col = 0; col < 2 * row - 1; col++)
                System.out.print("*");

            System.out.println();
        }

        System.out.printf("%" + (height) + "s", "I");
    }
}
