package exercise.pascal;

import static org.apache.commons.math3.util.CombinatoricsUtils.factorial;
import static stdlib.IOTools.readInt;

/**
 * https://de.wikipedia.org/wiki/Pascalsches_Dreieck
 */
public class Binomial {

    public static void main(String[] args) {

        int size = readInt("Pascal triangle [size]: ");

        for (int i = 0; i < size; i++) {
            System.out.printf("\n%" + (size - i) + "s", "");
            for (int j = 0; j <= i; j++)
                System.out.print(" " + Math.floorDiv(factorial(i), factorial(j) * factorial(i - j)));
        }
    }
}
