package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {

    // One shared Scanner for every method
    static Scanner scanner = new Scanner(System.in);

    // TODO: replace with the promo details given by your instructor
    static final String TBD = "Promo details not yet added";

    public static void main(String[] args) {
        dialUssdCode();
    }

    // Asks for the USSD code; opens the main menu only if it is correct
    public static void dialUssdCode() {
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String code = scanner.nextLine().trim();

        if (code.equals("*143#")) {
            promptMainMenu();
        } else {
            System.out.println("Invalid USSD code.");
        }
    }

    // Main menu loop: runs until the user subscribes or exits
    public static void promptMainMenu() {
        boolean running = true;
        String error = null;

        while (running) {
            clearScreen();
            System.out.println();
            System.out.println("        * Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.println("    [0] Exit");
            if (error != null) {
                System.out.println(error);
                error = null;
            }

            int choice = getInput("Enter a choice: ");

            // Each promo method returns true when the program should end
            switch (choice) {
                case 1 -> running = !goPlusPromo();
                case 2 -> running = !goPromo();
                case 3 -> running = !goExtraPromo();
                case 4 -> running = !unli5GPromo();
                case 5 -> running = !allNetPromo();
                case 0 -> running = false;
                default -> error = "Invalid choice. Please try again.";
            }
        }
    }

    // Each category method returns true to end the program, false to go back
    public static boolean goPlusPromo() {
        return promoMenu("Go+",
                new String[]{"Go+99", "Go+129", "Go+149"},
                new String[]{"Get 8 GB for all sites + 8GB", TBD, TBD});
    }

    public static boolean goPromo() {
        return promoMenu("Go",
                new String[]{"Go50", "Go90", "Go120"},
                new String[]{TBD, TBD, TBD});
    }

    public static boolean goExtraPromo() {
        return promoMenu("GoEXTRA",
                new String[]{"GoEXTRA99", "GoEXTRA129", "GoEXTRA149"},
                new String[]{TBD, TBD, TBD});
    }

    public static boolean unli5GPromo() {
        return promoMenu("UNLI 5G",
                new String[]{"UNLI 5G 99", "UNLI 5G 149", "UNLI 5G 199"},
                new String[]{TBD, TBD, TBD});
    }

    public static boolean allNetPromo() {
        return promoMenu("ALLNET",
                new String[]{"ALLNET99", "ALLNET149", "ALLNET199"},
                new String[]{TBD, TBD, TBD});
    }

    // Shared promo list menu used by the five category methods
    private static boolean promoMenu(String category, String[] names, String[] details) {
        String error = null;

        while (true) {
            clearScreen();
            System.out.println();
            System.out.println("        *** " + category + " Promos ***");
            for (int i = 0; i < names.length; i++) {
                System.out.println("    [" + (i + 1) + "] " + names[i]);
            }
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");
            if (error != null) {
                System.out.println(error);
                error = null;
            }

            int choice = getInput("Enter a choice: ");

            if (choice >= 1 && choice <= 3) {
                promoDetailsMenu(names[choice - 1], details[choice - 1]);
                return true;           // subscribing or exiting ends the program
            } else if (choice == 4) {
                return false;          // back to the main menu
            } else if (choice == 0) {
                return true;           // exit
            } else {
                error = "Invalid choice. Please try again.";
            }
        }
    }

    // Shows the promo details; Subscribe or Exit both end the program
    public static void promoDetailsMenu(String promoName, String description) {
        String error = null;

        while (true) {
            clearScreen();
            System.out.println();
            System.out.println("        *** " + promoName + " Promo ***");
            System.out.println("-> " + description);
            System.out.println("    [1] Subscribe");
            System.out.println("    [2] Exit");
            if (error != null) {
                System.out.println(error);
                error = null;
            }

            int choice = getInput("Enter a choice: ");

            if (choice == 1) {
                System.out.println();
                System.out.println("You are now subscribed to " + promoName);
                return;
            } else if (choice == 2) {
                return;
            } else {
                error = "Invalid choice. Please try again.";
            }
        }
    }

    // Keeps asking until the user enters a valid integer
    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Clears the terminal using ANSI escape codes
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}