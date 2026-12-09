package com.joysistvi.s10.discussion;

import java.sql.SQLOutput;
import java.util.Scanner;

public class LoginProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "xyzcarlo@gmail.com";
        String registeredPassword = "xyzcarlo";

        final int MAX_ATTEMPTS = 3;
        boolean loggedIn = false;

        System.out.println("=== LOGIN ===");

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print("Enter email: ");
            String email = scanner.nextLine();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                System.out.println("Login successful. Welcome to CodeGo");
                loggedIn = true;
                break; // stop looping, no more attempts needed

            } else {
                int remaining = MAX_ATTEMPTS - attempt;
                System.out.println("Invalid email or password. Attempts left: " + remaining);
            }

        }

        if (!loggedIn) {
            System.out.println("Too many failed attempts. Account locked.");
        }
        scanner.close();

    }

}