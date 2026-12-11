
package ua.khpi.oop1.lab05;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int number = scan.nextInt();

        while (number < 0 || number > 999_999_999) {
            System.out.print("Invalid number. Try again: ");
            number = scan.nextInt();
        }

        if (number == 0) {
            System.out.println("Even = 1");
            System.out.println("Odd = 0");
            System.out.println("Reverse number = 0");
            return;
        }

        System.out.println(processNumber(number));
    }

    public static String processNumber(int number) {

        int even = 0;
        int odd = 0;
        int reversed = 0;

        while (number > 0) {

            int digit = number % 10;

            if (digit % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            reversed = reversed * 10 + digit;

            number = number / 10;
        }

        return "Even = " + even
                + "\nOdd = " + odd
                + "\nReverse number = " + reversed;
    }
}
