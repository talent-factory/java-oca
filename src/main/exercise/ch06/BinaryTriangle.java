package ch06;

import java.util.Scanner;

public class BinaryTriangle {
    public static void main(String[] args) {
        System.out.print("Enter the Number of Rows : ");

        Scanner keyboard = new Scanner(System.in);
        var number = keyboard.nextInt();

        var flag = true;

        for (var y = 0; y < number; y++) {
            for (var x = 0; x < (y + 1); x++) {
                System.out.print((flag) ? '1' : '0');
                flag = !flag;
            }

            System.out.println();
        }
    }
}
