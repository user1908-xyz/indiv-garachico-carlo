package com.joysistvi.s13.activity;

import java.util.Scanner;

public class UserAccount {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("*** User Registration ***");
        System.out.println("Please enter the details below:");
        System.out.println();

        // 1. Use Scanner to ask for all six values
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter middle name: ");
        String middleName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter address: ");
        String address = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        // 2. Create the object with the parameterized constructor
        UserAccount account = new UserAccount(firstName, middleName, lastName, address, email, password);

        // 3. Display the account by printing the object
        System.out.println();
        System.out.println(account);

        scanner.close();
    }
}