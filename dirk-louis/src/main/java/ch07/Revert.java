package ch07;

import stdlib.StdIn;
import stdlib.StdOut;

import java.util.Stack;

public class Revert {

    public static void main(String[] args) {

        StdOut.printf("Text eingeben: ");
        String word = StdIn.readLine();

        int length = word.length();

        // Die Buchstaben in einen Keller einfügen
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < length; i++) {
            stack.push(word.charAt(i));
        }

        // Elemente vom Stack entfernen und ausgeben
        StdOut.printf("Umgedreht    : ");
        for (int i = 0; i < length; i++) {
            StdOut.printf("%s", stack.pop());
        }

        StdOut.printf("\n");
    }
}
