package aufgaben.a3_27;

import static edu.stdlib.IOTools.*;

import java.io.PrintStream;

public class Aufgabe {

    private final static PrintStream out = System.out;

    public static void main(String[] args) {

        int number = readInt("Positive ganze Zahl: ");

        System.out.print("Zerlegt rückwaerts:  ");
        while (number > 0) {

            int reminder = number % 10;
            switch (reminder) {
                case 0 -> out.print("null ");
                case 1 -> out.print("eins ");
                case 2 -> out.print("zwei ");
                case 3 -> out.print("drei ");
                case 4 -> out.print("vier ");
                case 5 -> out.print("fünf ");
                case 6 -> out.print("sechs ");
                case 7 -> out.print("sieben ");
                case 8 -> out.print("acht ");
                case 9 -> out.print("neun ");
            }
            number /= 10;
        }
    }
}
