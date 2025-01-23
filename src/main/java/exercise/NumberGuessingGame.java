/*
 * Released under MIT License
 *
 * Copyright (©) 2025. Daniel Senften
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights to
 * use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies
 * of the Software, and to permit persons to whom the Software is furnished to
 * do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES
 * OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NON INFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
 * WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE
 * OR OTHER DEALINGS IN THE SOFTWARE.
 */

package exercise;

import java.util.Random;
import java.util.Scanner;

/**
 * <strong>Aufgabe 1</strong>
 * <p>
 * Implementieren Sie ein einfaches Zahlenratespiel:
 *   <ul>
 *     <li>Das Programm verwendet eine feste Zahl zwischen 1 und 100</li>
 *     <li>Der Benutzer hat maximal 7 Versuche zum Raten</li>
 *     <li>Nach jedem Versuch gibt das Programm einen Hinweis (zu hoch/zu niedrig)</li>
 *     <li>Verwenden Sie eine while-Schleife für die Rateversuche</li>
 *   </ul>
 * </p>
 */
public class NumberGuessingGame {

    // Maximum number of attempts allowed
    private static final int MAX_ATTEMPTS = 7;

    // Create random number generator
    private static final Random random = new Random();

    // Create scanner for user input
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Generate random number between 1 and 100
        final int TARGET_NUMBER = random.nextInt(100) + 1;

        // Counter for the attempts
        int attemptNumber = 1;

        // Variable for the guessed number
        int guess = 0;

        // Welcome message and game explanation
        System.out.println("\nWelcome to the Number Guessing Game!");
        System.out.println("I have thought of a number between 1 and 100.");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it.");

        // Loop for the guessing attempts
        while (attemptNumber <= MAX_ATTEMPTS && guess != TARGET_NUMBER) {
            // Display attempt number and prompt
            System.out.print("\nYour attempt " + attemptNumber + ": ");

            guess = scanner.nextInt();

            // Check if number is in valid range
            if (guess < 1 || guess > 100) {
                System.out.println("Please enter a number between 1 and 100!");
                continue;  // Skip this attempt if number is invalid
            }

            // Check if the guess is correct
            if (guess == TARGET_NUMBER) {
                System.out.println("\nCorrect! You guessed the number in " +
                        attemptNumber + " attempts!");
            } else {
                // Provide hint whether the target number is higher or lower
                if (guess < TARGET_NUMBER) {
                    System.out.println("The number is higher!");
                } else {
                    System.out.println("The number is lower!");
                }

                // Check if there are attempts remaining
                if (attemptNumber == MAX_ATTEMPTS) {
                    System.out.println("\nGame Over! The number was: " + TARGET_NUMBER);
                }
            }

            // Increment attempt counter
            attemptNumber++;
        }

        // Close the scanner
        scanner.close();
    }

}
