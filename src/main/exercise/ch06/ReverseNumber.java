package ch06;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        int num, reverse = 0;
        System.out.print("Enter a Number : ");

        Scanner keyboard = new Scanner(System.in);
        num = keyboard.nextInt();

        while (num > 0) {
            reverse = (reverse * 10) + num % 10;
            num /= 10;
        }

        System.out.println("Reverse of Entered Number: " + reverse);
    }
}
