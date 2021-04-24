package exercise.pascal;

import static stdlib.IOTools.readInt;

@SuppressWarnings("DuplicatedCode")
public class Triangle {

    public static void main(String[] args) {

        int size = readInt("Pascal triangle [size]: ");
        int[][] array = new int[size][size];

        // Calculate triangle
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (j == 0 || i == j)
                    array[i][j] = 1;
                if (i > 1 && j > 0)
                    array[i][j] = array[i - 1][j - 1] + array[i - 1][j];
            }
        }

        // Output triangle
        for (int i = 0; i < size; i++) {
            System.out.printf("\n%" + (size - i) + "s", "");
            for (int j = 0; j < size; j++) {
                if (j <= i)
                    System.out.print(" " + array[i][j]);
            }
        }
    }
}
