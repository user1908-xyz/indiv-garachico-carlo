package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        // Read five numbers
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Display, sum, highest, lowest
        int sum = 0;
        int highest = numbers[0];
        int lowest = numbers[0];

        System.out.print("\nNumbers entered:");
        for (int n : numbers) {
            System.out.print(" " + n);
            sum += n;
            if (n > highest) highest = n;
            if (n < lowest) lowest = n;
        }

        double average = (double) sum / numbers.length;

        System.out.println();
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);

        input.close();
    }
}