package com.joysistvi.practice.folder;
import java.util.Scanner;

public class ArithmeticOperators {
    private static String system;
       /* Arithmetic Operators

              -- decrement           x + y Sum               x/y Quotient      x-- Subtract 1
              ++ increment           x - y Difference        x%y Remainder
              % modulus              x * y Product           ++  Add 1
         */

    public static void main(String[] args) {
        /* int x = 10;
        int y = 6;

        System.out.println((x/y) + " remainder: " + (x%y));

        double num1 = x;
        double num2 = y; */

        Scanner scanner = new Scanner(System.in);

        System.out.print("Type the number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Type next number: ");
        double num2 = scanner.nextDouble();

        double result = num1 + num2;

        System.out.println(result);

    }
}
