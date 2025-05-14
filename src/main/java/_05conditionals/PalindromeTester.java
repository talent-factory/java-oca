package _05conditionals;

import java.util.Scanner;

import static edu.stdlib.IOTools.*;
/**
 * Demonstrates the use of nested while loops.
 *
 * @author Lewis/Loftus
 */
public class PalindromeTester {

    /**
     * Tests strings to see if they are palindromes.
     */
    public static void main(String[] args) {
        String str, another = "y";
        int left, right;

        try (Scanner scan = new Scanner(System.in)) {
            while (another.equalsIgnoreCase("y")) { // allows y or Y

            str = readString("Enter a potential palindrome:");

            left = 0;
            right = str.length() - 1;

            while (str.charAt(left) == str.charAt(right) && left < right) {
                left++;
                right--;
            }

            System.out.println();

            if (left < right)
                System.out.println("That string is NOT a palindrome.");
            else
                System.out.println("That string IS a palindrome.");

            System.out.println();
            System.out.print("Test another palindrome (y/n)? ");
            another = scan.nextLine();
            }
        }
    }
}
