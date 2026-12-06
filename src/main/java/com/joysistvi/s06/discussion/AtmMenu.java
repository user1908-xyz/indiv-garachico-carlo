package com.joysistvi.s06.discussion;

import java.util.Scanner;

public class AtmMenu {

    public static void main(String[] args) {

        Scanner scanner =  new Scanner(System.in);

        System.out.println("***ATM Menu***");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("0. Exit");


        System.out.println("Enter your choice: ");
        int choice = scanner.nextInt();

            // Modern switch expression: it returns a value that we store in a variable 'message'
            // -> means choice matches the value
            // No 'break' needed
            String message = switch (choice) {
            case 1 -> "Check balance selected";
            case 2 -> "Withdraw selected";
            case 3 -> "Deposit selected";
            case 0 -> "Exiting.... Thank you";
            default -> "Invalid Option";
        };

        System.out.println(message);
        scanner.close(); // close the scanner


    }
}
