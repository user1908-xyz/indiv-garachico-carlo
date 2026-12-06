package com.joysistvi.s07.activity;

public class MultiplicationTablesNested_Activity {

    public static void main(String[] args) {

        // Outer loop: table numbers 1 to 10
        for (int number = 1; number <= 10; number++) {

            System.out.println("Multiplication Table of " + number);

            // Inner loop: multipliers 1 to 10
            for (int i = 1; i <= 10; i++) {
                System.out.println(number + " x " + i + " = " + (number * i));
            }

            System.out.println();
        }
    }
}