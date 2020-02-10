package ch06;

import java.util.Scanner;

public class PascalTriangle {
    public static void main(String[] args) {
        System.out.print("Pascal triangle [size]: ");

        Scanner keyboard = new Scanner(System.in);
        var number = keyboard.nextInt();

        int[][] array = new int[number][number];

        for (var y = 0; y < number; y++) {
            for (var x = 0; x < (y + 1); x++) {
                if (x == 0)
                    // Schreiben der Leerzeichen
                    for (var i = 0; i < number - (y + 1); i++)
                        System.out.print("  ");

                // Füllen des Arrays mit den korrekzten Zahlen
                array[y][x] = (y == 0 || x == 0)
                        ? 1
                        : array[y - 1][x - 1] + array[y - 1][x];

                // Ausgeben des Arrays
                if (array[y][x] != 0)
                    System.out.format("%2d  ", array[y][x]);
            }
            System.out.println();
        }
    }
}
